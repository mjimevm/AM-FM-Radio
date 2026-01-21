# AM-FM-Radio
Mis files de la Hoja de Trabajo 1 de Algoritmos y Estructura de Datos
Simulador de radio AM/FM desarrollado en Java para el curso de Algoritmos y Estructura de Datos.

## Requisitos Previos

- **Java 11** o superior
- **Maven 3.6+**

## Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/mjimevm/AM-FM-Radio.git
cd AM-FM-Radio
```

### 2. Compilar el proyecto

```bash
mvn clean install
```

### 3. Ejecutar la aplicación

```bash
mvn exec:java -Dexec.mainClass="org.radio. CUI"
```

O usando el JAR generado:

```bash
java -jar target/AM-FM-Radio-1.0.jar
```

## Ejecutar Tests

### Correr todos los tests

```bash
mvn test
```

### Correr un test específico

```bash
mvn test -Dtest=ChangeFMStationTest
```

### Ver reporte de tests

Los reportes se generan en:  `target/surefire-reports/`

## 📖 Uso

Al ejecutar la aplicación, verás un menú interactivo: 

```
--- RADIO ---
1.  Prender
2. Cambiar AM/FM
3. Avanzar
4. Retroceder
5. Guardar estacion
6. Seleccionar estacion
7. Apagar
Opcion: 
```

### Funcionalidades

- **Encender/Apagar** el radio
- **Cambiar entre AM y FM**
- **Navegar frecuencias**: 
  - AM: 530 - 1610 KHz (incrementos de 10)
  - FM: 87.9 - 107.9 MHz (incrementos de 0.2)
- **Guardar hasta 12 emisoras** favoritas
- **Seleccionar emisoras** guardadas

## Estructura del Proyecto

```
src/
├── main/java/org/radio/
│   ├── IRadio.java           # Interfaz principal
│   ├── CarRadioA.java        # Implementación del radio
│   ├── StationValue.java     # Modelo de emisora
│   ├── Type.java             # Enum AM/FM
         └── CUI.java              # Interfaz de usuario
└── test/java/radio/
    ├── AMWrapAroundTest.java
    ├── ChangeFMStationTest.java
    └── ChangeAMStationTest.java
```

## Diagrama UML

```
                    IRadio
                <<interface>>
                      △
                      ┆ implementa
                      ┆
                  CarRadioA
                      ◆
                      │ composición
                      │
                StationValue ────> Type
                             asocia  <<enum>>
```

## Comandos Maven Útiles

| Comando | Descripción |
|---------|-------------|
| `mvn clean` | Limpia archivos compilados |
| `mvn compile` | Compila el código fuente |
| `mvn test` | Ejecuta los tests |
| `mvn package` | Genera el JAR |
| `mvn clean install` | Limpia, compila, testea y empaqueta |

## Tests Incluidos

-  Cambio de estación AM
-  Cambio de estación FM (avanzar/retroceder)
-  Wrap-around de frecuencias AM (530 ↔ 1610)
-  Guardar y seleccionar emisoras

## Licencia

Proyecto académico - Universidad Del Valle De Guatemala

## Autores

- **Jimena Vásquez**
- **Alejandro Sagastume**

---

**Hoja de Trabajo 1** - Algoritmos y Estructura de Datos
