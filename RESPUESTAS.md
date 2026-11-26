# Respuestas – Singleton

## Salida obtenida

```
New AppConfig instance created!
Theme: Dark, Language: EN
Theme: Dark, Language: EN
Are these the same instance? true
```

El mensaje "New AppConfig instance created!" aparece una sola vez: aunque se pida la configuración dos veces, solo existe un objeto.

## Problema inicial

Con dos `new AppConfig()`, `config1` y `config2` eran objetos distintos. Al cambiar el tema en `config1` a "Dark", `config2` seguía en "Light", y `config1 == config2` daba `false`. Dos partes del programa podían trabajar con configuraciones diferentes.

## Reflexión final

**¿Cuál es el resultado de `(config1 == config2)`?** `true`. Ambas variables apuntan al mismo objeto, por eso el cambio de tema hecho con `config1` también se ve con `config2`.

**¿Por qué `instance` debe ser `static`?** Porque debe pertenecer a la clase, no a un objeto. Así existe una sola copia compartida y `getInstance()` (que también es estático) puede devolverla sin que antes exista un objeto. Si no fuera estático, cada objeto tendría su propio campo y no habría manera de llegar a él sin crear un objeto primero.

**¿Qué ventaja tiene una única instancia de configuración?** Toda la aplicación lee y modifica los mismos valores, así que no hay inconsistencias. Además, la configuración se carga una sola vez y es fácil de encontrar desde cualquier parte del código.

**¿Principal desventaja de la inicialización ansiosa?** La instancia se crea al cargar la clase aunque nunca se use. Si crearla es costoso (leer archivos, conectarse a algo), ese costo se paga siempre y al inicio. Tampoco permite pasarle parámetros que solo se conocen después.

**¿Qué problema aparece si el Singleton guarda estado global y la aplicación crece?** Se vuelve una dependencia oculta: cualquier clase puede cambiar el estado, así que es difícil saber quién lo modificó y aparecen errores difíciles de rastrear. También complica las pruebas (el estado se arrastra de una prueba a otra y no se puede sustituir por un objeto falso) y, con varios hilos, puede haber problemas de concurrencia si se modifica sin sincronización.
