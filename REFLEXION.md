# Reflexión — Práctica de sensores (StepCounter)

## 1. Sensor dedicado frente a acelerómetro

`TYPE_STEP_COUNTER` entrega un total de pasos procesado por el dispositivo, por lo que evita que cada aplicación tenga que detectar picos de aceleración y clasificar movimientos manualmente. Suele ofrecer resultados más estables y puede aprovechar hardware de bajo consumo. Si no existe ese sensor, primero informaría al usuario; como mejora futura podría implementar detección con acelerómetro y filtros, aclarando que la precisión y el gasto de batería pueden variar.

## 2. Permiso en tiempo de ejecución

`ACTIVITY_RECOGNITION` protege datos que permiten inferir hábitos de movimiento y actividad cotidiana. Por eso la aplicación debe explicar antes de pedirlo que necesita acceder a la actividad física para contar pasos y que los datos se almacenarán localmente. Si el usuario rechaza el permiso, mostraría un mensaje claro y dejaría disponible una explicación de cómo activarlo desde Ajustes, sin cerrar inesperadamente la app.

## 3. Contador acumulado y límites de StepStore

`TYPE_STEP_COUNTER` devuelve pasos desde el último arranque del teléfono, no un conteo que se reinicie automáticamente a medianoche. `StepStore` guarda la fecha y un valor inicial (baseline) en `SharedPreferences`, y resta ese punto de referencia de las siguientes lecturas. Si cambia la fecha, establece una nueva referencia; si el total baja tras un reinicio, ajusta la referencia. Esto **no** recupera de forma exacta los pasos anteriores a la primera lectura del nuevo día ni los pasos acumulados antes de un reinicio que todavía no se hayan guardado por separado. Si la app está cerrada durante el cambio de día o se cambia el huso horario, la distribución histórica puede resultar imprecisa. Para un historial más confiable usaría una base de datos local con registros fechados, manejo explícito de reinicios y una fuente de datos de actividad apropiada, con consentimiento del usuario.

## 4. Privacidad y batería

Guardar los datos únicamente en el dispositivo reduce la exposición a servidores externos, evita transmitir hábitos de actividad y puede funcionar sin conexión. Para sincronizar con un servidor pediría consentimiento, explicaría qué se guarda y para qué, usaría comunicaciones cifradas, limitaría los datos al mínimo necesario y permitiría eliminarlos. Para cuidar batería evitaría sondeos continuos y usaría eventos del sensor y sincronización eficiente.

## 5. Mejoras y usuarios beneficiados

Agregaría una meta diaria configurable y un historial semanal con gráfica, así como una estimación aproximada de distancia. Podría ayudar a personas que desean mantener una rutina de caminatas o monitorear sus objetivos cotidianos. Para mayor accesibilidad usaría texto grande, contrastes suficientes, botones claros y metas adaptables; también evitaría presentar el conteo como una medición médica exacta.
