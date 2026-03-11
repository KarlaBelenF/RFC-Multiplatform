Proyecto Calculate Tip - Kotlin Compose Multiplatform 
En este proyecto se refactorizó una app existente (codelab "Calculate Tip) que es una calculadora interactiva de propinas que es capaz de calcular y redondear la propina ingresando el importe de la factura y el porcentaje de propina. 
Se realizó con un enfoque de escritorio y móvil usando KMP. El desarrollo se centró en implementar código limpio, cumpliendo con los siguientes requerimientos técincos: 
* La clase TipCalculatorViewModel en commonMain hereda de ViewModel y en esta se encuentran las variables de estado de la UI con su encapsulamiento, la lógica para calcular las propinas y la función sobreescrita onCleared con la impresión a consola cuando se cierre la ventana Desktop.
* La lógica de cálculo y el estado del ViewModel están en commonMain lo que permite que sea usada por Desktop y Android, las cuales llaman a la App y la App llama a commonMain.
* La pantalla composable TipCalculatorScreen lee el estado de ViewModel, tiene el Disposable Effect para el monitoro de entrada y salida de la composición e invoca métodos del ViewModel en respuesta a eventos de la UI.
* La estructura del proyecto es ordenada.

Instrucciones para ejecutar en Desktop: 
1.Abrir el proyecto en el IDE. 
2.Sincronizar el proyecto con Gradle. 
3.Seleccionar "composeApp [jvm]" en el menú de ejecución. 
4.Hacer click en "Run". 

Instrucciones para ejecutar en Android: 
1. Seleccionar la configuración de ejecución "composeApp".
2. Elegir un emulador o dispositivo físico conectado.
3. Hacer click en "Run".

Evidencia de ejecución:
Aplicación en funcionamiento
<img width="779" height="587" alt="image" src="https://github.com/user-attachments/assets/781f7e46-ebc6-49e4-8e83-1ec02116accc" />

Logs de Ciclo de Vida

<img width="808" height="136" alt="image" src="https://github.com/user-attachments/assets/4b5c3b51-8917-423b-9fb8-3313f4b2cd60" />

Conclusión:
Al migrar esta aplicación a Kotlin Compose Multiplatform aprendí y ví la utilidad del ViewModel para separar la lógica en el commonMain y guardar datos importantes. También al usar StateFlow se logró una interfaz de usuario capaz de reaccionar a los cambios de estado eficientemente y facilitando la escalabilidad del proyecto.
