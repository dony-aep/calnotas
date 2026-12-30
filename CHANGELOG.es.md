# Registro de cambios

[English](CHANGELOG.md) | **Español**

Todos los cambios relevantes de CalNotas se documentan en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/),
y este proyecto sigue [Versionado Semántico](https://semver.org/lang/es/spec/v2.0.0.html).

## [Sin publicar]

## [2.3.0] - 2026-12-30

### Añadido
- Acerca de tiene una pantalla de Licencias con las bibliotecas, la fuente y los iconos que usa la app, y el texto completo de cada licencia.
- En Android 12 o posterior, las barras del logo se mueven una vez al abrir la app.

### Cambiado
- Todos los iconos son ahora de Lucide, incluidos los de las barras y las calculadoras.
- Todas las pantallas, salvo la de inicio, abren con un título grande que sube y se encoge en la barra superior al desplazarte, y queda siempre a la vista.
- Configuración se lee más rápido: los títulos de sección llevan el color del tema, los iconos van sin fondo y desaparecen las descripciones que repetían el título.
- El idioma es una fila de Configuración que muestra el actual y abre un diálogo para cambiarlo. Se sigue aplicando al tocarlo.
- Acerca de muestra al desarrollador en una línea al final, en lugar de una fila de la lista.
- La calculadora personalizada usa su propio lila en el botón de agregar, igual que el botón que la abre desde Ayuda, y el icono de eliminar de cada campo va sin fondo.
- Todos los diálogos comparten el mismo estilo de título, y la acción que reinicia la calculadora personalizada sale en rojo porque no se puede deshacer.

### Corregido
- Algunos textos, como el nombre de la app en Acerca de y los números de versión en Buscar actualizaciones, salían con la fuente del sistema en lugar de Google Sans.
- Los números de la escala de 0 a 5 de la calculadora estándar también salían con la fuente del sistema.
- Al escribir rápido en un campo de las calculadoras se podían perder letras o números.
- En español, las notas que escribes se ven con coma decimal, como los resultados. Antes aparecían 4.2 y 1,05 en la misma pantalla.
- En español, el subrayado ondulado de Ayuda se dibujaba bajo las palabras equivocadas del titular.
- En inglés, la barra del inicio ya no tapa una esquina del botón de la calculadora personalizada en teléfonos de pantalla pequeña.

## [2.2.1] - 2026-12-22

### Cambiado
- La interfaz usa la versión estable de Material 3 Expressive (1.5.0) en lugar de una versión preliminar. Las funciones y las calculadoras guardadas siguen igual.

## [2.2.0] - 2026-10-04

### Añadido
- Ayuda tiene un botón que abre la calculadora que estabas leyendo.
- Configuración muestra una vista previa pequeña de cada tema, para ver cómo queda antes de elegirlo.
- La calculadora personalizada muestra la nota que llevas aunque los porcentajes todavía no sumen 100 %.

### Cambiado
- Nueva pantalla de inicio con formas de Material 3 Expressive: la calculadora estándar es una galleta redonda y la personalizada un cuadrado inclinado que muestra los campos que guardaste. Las dos se hunden y cambian de forma al presionarlas, y el saludo y las formas del fondo cambian según la hora del día.
- La calculadora estándar muestra tu nota arriba, dentro de un anillo que se llena a medida que escribes las notas, seguida de lo que te falta y de dónde estás en la escala de 0 a 5. Solo se pone en rojo cuando el 3,0 ya no es alcanzable, no mientras faltan notas.
- La calculadora personalizada muestra cómo se reparten tus porcentajes y cuánto falta asignar o cuánto sobra de 100 %. La nota para aprobar se edita junto al resultado.
- Ayuda, Configuración, Acerca de y Buscar actualizaciones comparten el aspecto de las calculadoras: el título arriba, el botón de volver en una barra flotante abajo y una forma de Material 3 Expressive al fondo. Sus listas agrupadas usan el estilo de lista segmentada en lugar de una imitación hecha a mano.
- Ayuda tiene una pestaña para cada calculadora. Dibuja a escala lo que pesa cada nota, resuelve un ejemplo paso a paso y muestra las pistas de predicción tal como se ven en la calculadora.
- El tema y el idioma se eligen en la misma pantalla de Configuración y se aplican al tocarlos. Esto reemplaza el diálogo de tema con «Cancelar» y «Aceptar» de la 2.1.0 y la hoja de idioma.
- Buscar actualizaciones le da a cada resultado su propia forma: un indicador de carga mientras busca, un sol cuando estás al día, las novedades en una lista cuando hay una versión nueva y un botón para reintentar cuando no hay conexión.
- Acerca de muestra el logo de la app dentro de la galleta del inicio, con el sitio web y el desarrollador debajo.
- El APK pesa cerca de un tercio de lo que pesaba (5,8 MB frente a los 17,9 MB de la 2.1.0), así que se descarga e instala más rápido. Las calculadoras personalizadas guardadas se conservan al actualizar.
- Los iconos vienen ahora de Material Symbols, el conjunto que Google mantiene hoy; algunos se ven ligeramente distintos.
- Las pantallas entran y salen deslizándose en lugar de fundirse durante 0,7 s, así que dos pantallas ya no se transparentan una sobre otra al navegar. La calculadora personalizada guardada aparece ya cargada mientras su pantalla entra.
- En Android 12 y posteriores, la pantalla de inicio usa el color de fondo dinámico del sistema en lugar de un gris fijo.

### Corregido
- Ya se puede borrar una calculadora personalizada guardada: «Reiniciar» pide confirmación y elimina también la copia guardada. Antes, al quitar todos los campos lo guardado seguía intacto y los campos antiguos volvían la próxima vez que se abría la calculadora.
- Al volver el tema a «Predeterminado del sistema», la app sigue de inmediato el modo claro u oscuro del teléfono. Antes, después de elegir «Claro» u «Oscuro», la app se quedaba con ese tema hasta reiniciarla.

## [2.1.0] - 2026-06-30

### Añadido
- Panel de predicción de nota para la calculadora por defecto: aparece automáticamente a medida que se ingresan notas, mostrando la nota uniforme mínima necesaria en todos los campos vacíos restantes para alcanzar la nota de aprobación (3.0).
- Sugerencia de predicción por campo (`Sugerido: ≥ X.X`) mostrada debajo de cada campo vacío como referencia rápida.
- Sugerencia de nota de seguridad mostrada debajo del siguiente campo vacío relevante cuando esa única nota por sí sola puede garantizar el aprobado (asumiendo 0.0 en el resto de campos).
- Documentación de la predicción de nota añadida a la pantalla de Ayuda, en la sección de la calculadora por defecto.
- Se porta la funcionalidad de predicción de nota desde la aplicación web (CalNotas Web v4.6.0) para mantener ambas aplicaciones a la par.

### Cambiado
- El diálogo de selección de tema ahora escalona la selección en lugar de aplicarla de inmediato: elegir una opción solo previsualiza la selección, y esta se aplica únicamente al confirmar con los nuevos botones "Cancelar"/"Aceptar".

### Corregido
- Se corrigió que el contenido se desplazara brevemente hacia arriba y volviera a su posición al cambiar de tema (claro/oscuro/sistema) desde Ajustes. El fix de `locale` para el parpadeo de idioma no cubría `uiMode`, por lo que un cambio de tema real seguía generando una recreación completa de la Activity (invisible, pero el estado de scroll/altura de la barra superior colapsable se reseteaba brevemente durante la reconstrucción, causando el salto). Se añadió `uiMode` a `android:configChanges` de `MainActivity` junto a `locale`, de modo que los cambios de tema se manejan igual: sin recreación, solo recomposición.
- La calculadora por defecto ahora redondea cada subtotal de "Corte" a 2 decimales antes de sumar, coincidiendo con el ejemplo resuelto ya documentado en la pantalla de Ayuda y con el cálculo de la aplicación web (antes se sumaban los productos sin redondear).
- Se corrigieron colores de bajo contraste/desvaídos en filas de listas (Ajustes, Acerca de, Ayuda) y en tarjetas de información/resultado con color (destacados de Ayuda, tarjetas de resultado y predicción de ambas calculadoras, pantalla de Actualización). Las filas de listas ahora usan `surfaceContainerHigh` en lugar de mezclarse con el tono de su tarjeta contenedora, y las tarjetas con color usan colores de contenedor sólidos con colores de texto `on*Container` explícitos en lugar de contenedores con transparencia combinados con texto calibrado a opacidad completa.
- Se corrigieron dobles signos de porcentaje literales (`%%`) que aparecían en varios textos de la pantalla de Ayuda que no tenían argumentos de formato para activar el colapso de escape de Android.
- Se corrigió un destello/parpadeo al iniciar en el que la aplicación se renderizaba brevemente en el idioma y tema del sistema antes de cambiar a la preferencia guardada. Los cambios de idioma ya no generan una recreación completa de la Activity en un inicio en frío (se adopta `autoStoreLocales` de AppCompat, que restaura el idioma guardado antes de que la Activity siquiera se cree); el primer frame de Compose para el tema ahora se inicializa desde una caché síncrona en lugar de un valor por defecto fijo.
- Se corrigió un destello de pantalla en negro que aparecía brevemente al cambiar el idioma de la aplicación desde Ajustes mientras la aplicación estaba en ejecución (confirmado mediante análisis de grabación de pantalla cuadro por cuadro). La Activity ya no se recrea ante un cambio de idioma en caliente (`configChanges="locale"`); en su lugar, Compose recompone la interfaz con el nuevo idioma. También se añadieron colores explícitos de `windowBackground` claro/oscuro y se sincronizó la elección de tema de la aplicación con el modo día/noche nativo de `AppCompatDelegate`, de modo que cualquier transición de ventana nativa (por ejemplo, al iniciar la app) use un fondo acorde al tema en lugar de negro por defecto.
- Se corrigió un glitch visual poco frecuente (confirmado mediante una captura de pantalla en tiempo real) en el que el diálogo de selección de tema podía renderizarse brevemente con los colores del tema anterior mientras la pantalla detrás ya había cambiado, justo cuando el diálogo se estaba cerrando. `AlertDialog` congela su contenido mientras reproduce su animación de salida, por lo que llamar a `AppCompatDelegate.setDefaultNightMode` en el mismo instante en que el diálogo comienza a cerrarse podía competir con ese frame congelado. El cambio de tema nativo ahora se difiere un frame para que la animación de salida del diálogo siempre capture un frame estable y ya correcto.

---

## [2.0.0] - 2026-04-29

### Añadido
- Flujo de firma nativo para releases de Android con configuración basada en keystore.
- Generación de APK lista para distribución en GitHub Releases.
- Nuevo paquete de logos de la aplicación integrado en los recursos de Android.
- Variantes de logo claro/oscuro dedicadas para las pantallas de Inicio y Acerca de.
- Documentación del proyecto y galería de capturas de pantalla actualizadas.

### Cambiado
- Migración completa de la implementación en Flutter/Dart a Kotlin + Jetpack Compose.
- Interfaz modernizada con componentes y theming de Material 3 Expressive.
- Arquitectura de la app actualizada a patrones nativos de Android (Compose, ViewModel, DataStore, Retrofit).
- Branding de Inicio y Acerca de actualizado para usar el nuevo logo de CalNotas.

### Seguridad
- Credenciales de firma externalizadas mediante `keystore.properties` (excluido del control de versiones).

---

## [1.1.0] - 2026-01-20

### Añadido
- Verificador de actualizaciones vía la API de GitHub Releases.
- Integración con el servicio de GitHub para metadatos de releases.
- Servicio de preferencias persistentes.

### Cambiado
- Actualización de estilo a Material 3 Expressive en el código base de Flutter.
- Mejoras de tipografía y barra de herramientas.

### Corregido
- Consistencia de colores y uso de APIs obsoletas en la implementación de Flutter.

---

## [1.0.0] - 2025-04-30

### Añadido
- Lanzamiento público inicial.
- Calculadoras de notas por defecto y personalizada.
- Soporte de tema (claro, oscuro, sistema).
- Interfaz bilingüe (español e inglés).
- Secciones de Ayuda y Acerca de.
