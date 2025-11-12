#include <MySQL_Connection.h>
#include <SPI.h>
#include <Ethernet.h>
#include <MySQL_Cursor.h>
#include <WiFi.h>
#include <Wire.h>
#include <BH1750.h>

#include "config.h"

WiFiClient client;
MySQL_Connection conn((Client *)&client);
MySQL_Cursor *cursor;

BH1750 lightMeter;

int movimientoPin = 23;    // El pin donde se conecta el sensor de movimiento
const int micPin = 5; // Pin analógico al que está conectado el micrófono

int espera = 100;

void setup() {

  // Configuración de pines de LEDs como salidas
  pinMode(13, OUTPUT); // Configura el pin 13 como salida
  pinMode(12, OUTPUT); // Configura el pin 12 como salida
  pinMode(14, OUTPUT); // Configura el pin 14 como salida
  pinMode(26, OUTPUT); // Configura el pin 26 como salida
  pinMode(27, OUTPUT); // Configura el pin 27 como salida
  pinMode(25, OUTPUT); // Configura el pin 25 como salida
  pinMode(33, OUTPUT); // Configura el pin 33 como salida
  pinMode(32, OUTPUT); // Configura el pin 32 como salida
  pinMode(35, OUTPUT); // Configura el pin 35 como salida
  pinMode(34, OUTPUT); // Configura el pin 34 como salida
  pinMode(19, OUTPUT); // Configura el pin 19 como salida

  // Configuración de pines como entradas
  pinMode(movimientoPin, INPUT);    // Configurar el pin 23 como entrada

  //Iniciar sensor de luz
  lightMeter.begin(); // Inicia el sensor de luz BH1750
  
  Serial.begin(9600); // Inicia la comunicación serial para depuración
  WiFi.begin(ssid, wifiPassword); // Conexión a la red WiFi
  Serial.print("Conectando a la red WiFi");

  while (WiFi.status() != WL_CONNECTED) { // Espera a que la conexión esté establecida
    delay(1000);
    Serial.print(".");
  }

  Serial.println("");
  Serial.println("Conexión establecida a la red WiFi");

  Wire.begin(); // Inicia el bus I2C
  lightMeter.begin(); // Inicia el sensor de luz BH1750

  // Conexión a la base de datos MySQL
  if (conn.connect(server, port, user, dbPassword)) {
    Serial.println("Conexión a la base de datos exitosa");
  } else {
    Serial.println("Error de conexión a la base de datos");
  }
}

void loop() {
 // Verificar el estado de cada botón
  if (atoi("USE prijammin; SELECT Auto FROM Dispositivo WHERE ID_Machine = 1;") == 1) { // Verificar que Luz esta en automático

    //Sensor de Luz
    uint16_t lux = lightMeter.readLightLevel(); // Lee el nivel de luz
    int luzBBDD;
    luzBBDD = lux / 255 * 100;
    Serial.print("Luminosidad: ");
    Serial.print(luzBBDD);

    if (lux > 750) { // Si la luminosidad es mayor que 750 lux

      ledcWrite(13, 32); // Brillo aproximado al 5% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(12, 0);
      ledcWrite(14, 0);
      ledcWrite(26, 0); 
      ledcWrite(27, 0); 
      
    } else if (lux > 450 && lux < 750) { // Si la luminosidad es mayor que 450 y menor que 750 lux 
     
      ledcWrite(12, 64); // Brillo aproximado al 25% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(13, 0);
      ledcWrite(14, 0);
      ledcWrite(26, 0); 
      ledcWrite(27, 0); 
    
    } else if (lux > 150 && lux < 450) { // Si la luminosidad es mayor que 150 y menor que 450 lux 

      ledcWrite(14, 128); // Brillo aproximado al 50% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(12, 0); 
      ledcWrite(13, 0);
      ledcWrite(26, 0); 
      ledcWrite(27, 0);
    
    } else if (lux > 50 && lux < 150) { // Si la luminosidad es mayor que 50 y menor que 150 lux 

      ledcWrite(27, 191); // Brillo aproximado al 75% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(12, 0); 
      ledcWrite(13, 0); 
      ledcWrite(14, 0);
      ledcWrite(26, 0);
    
    } else { // Si la luminosidad es menor o igual que 50 lux

      ledcWrite(26, 255); // Brillo máximo
      // Apago el resto de leds 
      ledcWrite(12, 0);
      ledcWrite(13, 0);
      ledcWrite(14, 0);
      ledcWrite(27, 0);
      
    }  

  //Sensor de Sonido
  int audioValue = analogRead(micPin); // Lee el valor del micrófono entre (0-1023)
  int audioBBDD;
  audioBBDD = audioValue / 1023 * 100;
  Serial.print("Sonido: ");
  Serial.print(audioBBDD);

  if (audioValue > 820) { // Si el sonido es mayor que 820

      digitalWrite(33, 32); // Brillo aproximado al 5% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(32, 0);
      digitalWrite(35, 0);
      digitalWrite(19, 0); 
      digitalWrite(34, 0); 
      
    } else if (audioValue > 615 && audioValue < 820) { // Si el sonido es mayor que 615 y menor que 820
     
      digitalWrite(32, 64); // Brillo aproximado al 25% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(33, 0);
      digitalWrite(35, 0);
      digitalWrite(19, 0); 
      digitalWrite(34, 0); 
    
    } else if (audioValue > 410 && audioValue < 615) { // Si el sonido es mayor que 410 y menor que 615

      digitalWrite(35, 128); // Brillo aproximado al 50% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(32, 0); 
      digitalWrite(33, 0);
      digitalWrite(19, 0); 
      digitalWrite(34, 0);
    
    } else if (audioValue > 205 && audioValue < 410) { // Si el sonido es mayor que 205 y menor que 410

      digitalWrite(34, 191); // Brillo aproximado al 75% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(32, 0); 
      digitalWrite(33, 0); 
      digitalWrite(35, 0);
      digitalWrite(19, 0);
    
    } else { // Si el sonido es menor o igual que 205 lux

      digitalWrite(19, 255); // Brillo máximo
      // Apago el resto de leds 
      digitalWrite(32, 0);
      digitalWrite(33, 0);
      digitalWrite(35, 0);
      digitalWrite(34, 0);
      
    } 

  //Sensor de movimiento
  int movimientoBBDD;

  int movimientoValue = digitalRead(movimientoPin);  // Leer el estado del pin
  if (movimientoValue == HIGH) {
    // El sensor detectó un objeto cercano
    digitalWrite(25, HIGH);   // Encender el LED 25
    delay(100); 
    digitalWrite(25, LOW);   // Encender el LED 25
    delay(100); 
    digitalWrite(25, HIGH);   // Encender el LED 25
    delay(100); 
    digitalWrite(25, LOW);   // Encender el LED 25
    Serial.println("Objeto detectado!");
    movimientoBBDD = 1;
  } else {
    // El sensor no detectó ningún objeto cercano
    digitalWrite(25, LOW);    // Apagar el LED 7
    Serial.println("Ningún objeto detectado.");
    movimientoBBDD = 0;
  }

  // Insertar los datos en la base de datos
  if (conn.connected()) {
    MySQL_Cursor *cursor = new MySQL_Cursor(&conn);
    char query[128];
    sprintf(query, "USE prijammin; UPDATE Dispositivo SET iYellow = %d, iBlue = %d, bRed = %d WHERE ID_Machine = 1;", luzBBDD, audioBBDD, movimientoBBDD);
    cursor->execute(query);
    delete cursor;

    Serial.println("Datos insertados en la base de datos");
  } else {
    Serial.println("Error de conexión a la base de datos");
  }

  delay(2000); // Espera 2000 milisegundos antes de leer la luminosidad y el sensor nuevamente
  
} else {

    //Sensor de Luz
    int valorUser;
    valorUser = atoi("USE prijammin; SELECT iYellow FROM Dispositivo WHERE ID_Machine = 1;");
    Serial.print("Luz desde la BBDD: ");
    Serial.print(valorUser);
    valorUser = valorUser * 255 / 100;
    
    if (valorUser > 750) { // Si la luminosidad es mayor que 750 lux

      ledcWrite(13, 32); // Brillo aproximado al 5% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(12, 0);
      ledcWrite(14, 0);
      ledcWrite(26, 0); 
      ledcWrite(27, 0); 
      
    } else if (valorUser > 450 && valorUser < 750) { // Si la luminosidad es mayor que 450 y menor que 750 lux 
     
      ledcWrite(12, 64); // Brillo aproximado al 25% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(13, 0);
      ledcWrite(14, 0);
      ledcWrite(26, 0); 
      ledcWrite(27, 0); 
    
    } else if (valorUser > 150 && valorUser < 450) { // Si la luminosidad es mayor que 150 y menor que 450 lux 

      ledcWrite(14, 128); // Brillo aproximado al 50% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(12, 0); 
      ledcWrite(13, 0);
      ledcWrite(26, 0); 
      ledcWrite(27, 0);
    
    } else if (valorUser > 50 && valorUser < 150) { // Si la luminosidad es mayor que 50 y menor que 150 lux 

      ledcWrite(27, 191); // Brillo aproximado al 75% (valores entre 0 y 255)
      // Apago el resto de leds
      ledcWrite(12, 0); 
      ledcWrite(13, 0); 
      ledcWrite(14, 0);
      ledcWrite(26, 0);
    
    } else { // Si la luminosidad es menor o igual que 50 lux

      ledcWrite(26, 255); // Brillo máximo
      // Apago el resto de leds 
      ledcWrite(12, 0);
      ledcWrite(13, 0);
      ledcWrite(14, 0);
      ledcWrite(27, 0);
      
    }  

    //Sensor de sonido
    int audioValue = atoi("USE prijammin; SELECT iBlue FROM Dispositivo WHERE ID_Machine = 1;");
    Serial.print("Sonido desde la BBDD: ");
    Serial.print(audioValue);
    audioValue = audioValue * 1023 / 100;

    // Realizar la comparación de intensidad
    if (audioValue > 820) { // Si el sonido es mayor que 820

      digitalWrite(33, 32); // Brillo aproximado al 5% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(32, 0);
      digitalWrite(35, 0);
      digitalWrite(19, 0); 
      digitalWrite(34, 0); 
      
    } else if (audioValue > 615 && audioValue < 820) { // Si el sonido es mayor que 615 y menor que 820
     
      digitalWrite(32, 64); // Brillo aproximado al 25% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(33, 0);
      digitalWrite(35, 0);
      digitalWrite(19, 0); 
      digitalWrite(34, 0); 
    
    } else if (audioValue > 410 && audioValue < 615) { // Si el sonido es mayor que 410 y menor que 615

      digitalWrite(35, 128); // Brillo aproximado al 50% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(32, 0); 
      digitalWrite(33, 0);
      digitalWrite(19, 0); 
      digitalWrite(34, 0);
    
    } else if (audioValue > 205 && audioValue < 410) { // Si el sonido es mayor que 205 y menor que 410

      digitalWrite(34, 191); // Brillo aproximado al 75% (valores entre 0 y 255)
      // Apago el resto de leds
      digitalWrite(32, 0); 
      digitalWrite(33, 0); 
      digitalWrite(35, 0);
      digitalWrite(19, 0);
    
    } else { // Si el sonido es menor o igual que 205 lux

      digitalWrite(19, 255); // Brillo máximo
      // Apago el resto de leds 
      digitalWrite(32, 0);
      digitalWrite(33, 0);
      digitalWrite(35, 0);
      digitalWrite(34, 0);
      
    } 

  }

}
