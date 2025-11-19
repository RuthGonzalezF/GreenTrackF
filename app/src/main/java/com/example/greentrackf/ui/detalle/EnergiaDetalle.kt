package com.example.greentrackf.ui.detalle

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.greentrackf.model.listaEnergia

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalleEnergia(navController: NavController, energiaId: String?) {

    val energia = listaEnergia.find { it.id.toString() == energiaId }

    Column(modifier = Modifier.fillMaxSize()) {

        TopAppBar(
            title = { Text(energia?.titulo ?: "Detalle") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Atrás"
                    )
                }
            }
        )

        if (energia != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {

                Image(
                    painter = painterResource(id = energia.imagen),
                    contentDescription = energia.titulo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = Modifier.padding(16.dp)) {
                    when (energia.id) {
                        1 -> ContenidoEolica()
                        2 -> ContenidoSolar()
                        3 -> ContenidoHidroelectrica()
                        4 -> ContenidoMarina()
                        5 -> ContenidoGeotermica()
                        6 -> ContenidoBiomasa()
                        else -> Text("Contenido no disponible.")
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No se encontró la información de la energía.")
            }
        }
    }
}

// --- Contenidos Específicos ---

@Composable
private fun ContenidoBiomasa() {
    Column {
        DetalleTitulo("Biomasa: una fuente de energía renovable con múltiples aplicaciones")
        DetalleParrafo("La biomasa es una de las fuentes de energía renovable más antiguas utilizadas por el ser humano y sigue siendo esencial en la transición hacia sistemas energéticos más sostenibles. Se refiere a toda materia orgánica de origen vegetal o animal que puede ser aprovechada para producir energía, ya sea mediante combustión directa, procesos bioquímicos o transformación industrial.")

        DetalleTitulo("¿Qué es la biomasa?")
        DetalleParrafo("La biomasa es cualquier material orgánico que proviene de seres vivos o recientemente vivos. Esto incluye:\n- Restos agrícolas: paja, cáscaras, residuos de cosechas.\n- Residuos forestales: ramas, hojas, madera caída.\n- Desechos orgánicos urbanos: restos de comida, poda, residuos biodegradables.\n- Cultivos energéticos: plantas específicamente cultivadas para producir energía, como el miscanthus.\n- Biomasa animal: estiércol que puede transformarse en biogás.\n\nA diferencia de los combustibles fósiles, la biomasa forma parte del ciclo natural del carbono: las plantas absorben CO₂ durante su crecimiento y lo liberan al quemarse o descomponerse, por lo que su impacto neto sobre el clima puede ser considerablemente menor.")

        DetalleTitulo("¿Cómo se obtiene energía a partir de la biomasa?")
        DetalleParrafo("Existen distintos métodos:")
        DetalleItemNumerado("1. Combustión directa", "Consiste en quemar la biomasa (por ejemplo, pellets de madera) para generar calor, que puede usarse directamente para calefacción o para producir vapor y generar electricidad.")
        DetalleItemNumerado("2. Digestión anaeróbica (biogás)", "Microorganismos descomponen residuos orgánicos sin oxígeno, produciendo biogás, una mezcla de metano y CO₂ que puede emplearse como combustible.")
        DetalleItemNumerado("3. Pirólisis y gasificación", "Se calienta la biomasa en ausencia de oxígeno para obtener biocombustibles líquidos (bio-oil) o gaseosos (syngas).")
        DetalleItemNumerado("4. Producción de biocombustibles líquidos", "A partir de cultivos como maíz, caña de azúcar o aceites vegetales se obtienen bioetanol y biodiésel, utilizados para el transporte.")

        DetalleTitulo("Ventajas de la biomasa")
        DetalleCheck("Renovable y disponible de forma continua.", "", true)
        DetalleCheck("Reduce residuos al aprovechar desechos orgánicos.", "", true)
        DetalleCheck("Emisiones más bajas que los combustibles fósiles.", "", true)
        DetalleCheck("Puede generar empleo local en zonas rurales.", "", true)

        DetalleTitulo("Desventajas y desafíos")
        DetalleCheck("Puede competir con usos alimentarios de la tierra.", "", false)
        DetalleCheck("Emite contaminantes si no se controla la combustión.", "", false)
        DetalleCheck("Su disponibilidad depende del manejo sostenible de bosques y cultivos.", "", false)

        DetalleTitulo("Conclusión")
        DetalleParrafo("La biomasa es una alternativa energética versátil y renovable que, utilizada de manera sostenible, puede contribuir significativamente a reducir la dependencia de combustibles fósiles y a disminuir el impacto ambiental. Su potencial se encuentra tanto en la generación de energía eléctrica y térmica como en la producción de biocombustibles para transporte.")
    }
}

@Composable
private fun ContenidoEolica() {
    Column {
        DetalleTitulo("Energía eólica: una fuente renovable clave para un futuro sostenible")
        DetalleParrafo("La energía eólica es una de las energías renovables más importantes en la lucha contra el cambio climático. Aprovecha la fuerza del viento para generar electricidad de manera limpia, sin emisiones directas y con un impacto ambiental muy reducido. En las últimas décadas, su uso ha crecido rápidamente gracias a los avances tecnológicos y a su bajo costo de operación.")

        DetalleTitulo("¿Qué es la energía eólica?")
        DetalleParrafo("La energía eólica es la energía que se obtiene del movimiento del aire. Cuando el viento se desplaza, transporta energía cinética, y esta puede ser capturada por turbinas eólicas para transformarse en electricidad.\n\nLas turbinas modernas están compuestas por:\n- Aspas o palas, que giran con el viento.\n- Un rotor, que transmite el movimiento.\n- Un generador, que convierte el movimiento en energía eléctrica.\n- Una torre, que eleva el sistema para captar vientos más fuertes y estables.\n\nA diferencia de los combustibles fósiles, el viento es un recurso inagotable, y su uso no libera gases de efecto invernadero durante la generación energética.")

        DetalleTitulo("¿Cómo se obtiene energía a partir del viento?")
        DetalleParrafo("Existen varios pasos y procesos que permiten transformar el viento en electricidad:")

        DetalleItemNumerado("1. Captación del viento", "El viento mueve las palas de la turbina. Este movimiento depende de la velocidad y dirección del aire; por eso, las turbinas están equipadas con sistemas que las orientan automáticamente.")
        DetalleItemNumerado("2. Conversión mecánica", "El movimiento de las palas hace girar un eje conectado al rotor y a un generador. Este proceso convierte la energía del viento en energía mecánica.")
        DetalleItemNumerado("3. Generación eléctrica", "El generador, mediante inducción electromagnética, transforma la energía mecánica en energía eléctrica que puede ser usada en hogares, industrias y ciudades.")
        DetalleItemNumerado("4. Integración a la red", "La electricidad generada pasa por transformadores y cables, llegando al sistema eléctrico nacional para su distribución.")

        DetalleTitulo("Tipos de energía eólica")
        DetalleParrafo("La energía eólica puede aprovecharse de distintas maneras:")
        DetalleCheck("Eólica terrestre (onshore)", "Son los parques instalados en tierra firme.\nVentajas: instalación rápida y menores costos de mantenimiento.", true)
        DetalleCheck("Eólica marina (offshore)", "Turbinas situadas en el mar, donde los vientos son más constantes y fuertes.\nVentajas: mayor eficiencia y menor impacto visual en zonas urbanas.", true)
        DetalleCheck("Microeólica", "Pequeñas turbinas diseñadas para viviendas, empresas o zonas rurales aisladas.", true)

        DetalleTitulo("Ventajas de la energía eólica")
        DetalleCheck("Renovable, limpia e inagotable", "El viento no se consume y no produce emisiones contaminantes durante su uso.", true)
        DetalleCheck("Reduce la dependencia del petróleo y el gas", "Contribuye a diversificar las fuentes energéticas.", true)
        DetalleCheck("Bajo impacto ambiental", "La construcción de parques eólicos no contamina el suelo ni el agua.", true)
        DetalleCheck("Genera empleos locales", "Desde la instalación hasta el mantenimiento, impulsa economías regionales.", true)
        DetalleCheck("Costos competitivos", "Es una de las energías más baratas del mundo por kWh producido.", true)

        DetalleTitulo("Desventajas y desafíos")
        DetalleCheck("Variabilidad del viento", "Si no hay viento suficiente, la producción disminuye.", false)
        DetalleCheck("Impacto visual y sonoro", "Algunas comunidades consideran las turbinas ruidosas o molestas visualmente.", false)
        DetalleCheck("Posible riesgo para aves y murciélagos", "Debe planificarse correctamente la ubicación para evitar afectar fauna local.", false)
        DetalleCheck("Necesidad de espacio", "Los parques eólicos requieren terrenos amplios y despejados.", false)

        DetalleTitulo("Conclusión")
        DetalleParrafo("La energía eólica es una de las herramientas más prometedoras para construir un sistema energético sostenible. Su capacidad de generar electricidad limpia, su bajo impacto ambiental y su amplia disponibilidad la convierten en una pieza fundamental en la transición hacia energías renovables. Si se gestiona e instala de forma responsable, puede aportar grandes beneficios ambientales, económicos y sociales, contribuyendo significativamente a reducir la huella de carbono global.")
    }
}

@Composable
private fun ContenidoSolar() {
    Column {
        DetalleTitulo("Energía solar: una fuente renovable que transforma la luz del sol en electricidad limpia")
        DetalleParrafo("La energía solar es una de las fuentes renovables más importantes y de mayor crecimiento en el mundo. Aprovecha la radiación del sol —una fuente inagotable y disponible diariamente— para generar electricidad y calor de manera sostenible. Con el avance de la tecnología, esta energía se ha vuelto más accesible, eficiente y esencial en la transición hacia sistemas energéticos bajos en carbono.")

        DetalleTitulo("¿Qué es la energía solar?")
        DetalleParrafo("La energía solar es la energía que proviene de la radiación electromagnética del sol. Esta radiación puede transformarse en electricidad o en calor mediante diferentes tecnologías.\n\nLos principales sistemas solares incluyen:\n- Paneles solares fotovoltaicos, que convierten la luz en electricidad.\n- Paneles solares térmicos, que capturan el calor del sol para calentar agua.\n- Plantas solares de concentración, que utilizan espejos para dirigir la luz y generar electricidad mediante calor.\n\nA diferencia de los combustibles fósiles, la energía solar no produce emisiones durante su operación y el recurso solar es prácticamente ilimitado.")

        DetalleTitulo("¿Cómo se obtiene energía a partir del sol?")
        DetalleParrafo("Existen dos formas principales de aprovechar la energía solar:")

        DetalleItemNumerado("1. Energía solar fotovoltaica", "Es la más común y se basa en celdas fotovoltaicas hechas de materiales semiconductores (como el silicio). Cuando la luz del sol impacta estas celdas, los electrones se excitan y se genera una corriente eléctrica. Esta corriente se dirige a inversores y sistemas de distribución para su uso. Los paneles pueden instalarse en techos de viviendas, escuelas, industrias o en grandes extensiones de terreno (granjas solares).")
        DetalleItemNumerado("2. Energía solar térmica", "Aprovecha la radiación para calentar agua o aire. Es muy usada en sistemas de calefacción, agua caliente sanitaria y procesos industriales que requieren calor.")
        DetalleItemNumerado("3. Energía termosolar de concentración (CSP)", "Utiliza espejos que reflejan y concentran la luz solar en un punto para generar calor extremo. Ese calor produce vapor que mueve turbinas y genera electricidad. Se usa principalmente en grandes plantas solares.")

        DetalleTitulo("Aplicaciones de la energía solar")
        DetalleParrafo("La energía solar tiene múltiples usos en la vida diaria y en la industria:\n- Electricidad para hogares y empresas.\n- Carga de dispositivos electrónicos.\n- Calentamiento de agua.\n- Iluminación pública con paneles autónomos.\n- Bombeo de agua en zonas rurales.\n- Energía para satélites y estaciones espaciales.\n\nEs una de las tecnologías más versátiles dentro del campo energético.")

        DetalleTitulo("Ventajas de la energía solar")
        DetalleCheck("Renovable e inagotable", "El sol produce más energía en una hora que la que toda la humanidad consume en un año.", true)
        DetalleCheck("No genera contaminación durante su uso", "No emite gases de efecto invernadero ni produce ruido.", true)
        DetalleCheck("Costos en descenso", "La fabricación de paneles es cada vez más barata, lo que facilita su adopción.", true)
        DetalleCheck("Instalación flexible", "Funciona en techos, campos, desiertos, techos de autos, mochilas, etc.", true)
        DetalleCheck("Bajo mantenimiento", "Los paneles requieren solo limpieza ocasional.", true)

        DetalleTitulo("Desventajas y desafíos")
        DetalleCheck("Dependencia del clima", "La producción disminuye en días nublados o de lluvia.", false)
        DetalleCheck("No genera energía de noche", "Requiere baterías o apoyo de otras fuentes.", false)
        DetalleCheck("Espacio necesario", "Para grandes plantas solares se necesitan áreas amplias.", false)
        DetalleCheck("Impacto en la fabricación", "La producción de paneles implica procesos industriales que deben gestionarse de forma responsable.", false)

        DetalleTitulo("Conclusión")
        DetalleParrafo("La energía solar es una pieza fundamental en el camino hacia un sistema energético sostenible. Su capacidad de transformar la luz del sol en electricidad o calor sin contaminar, su amplia disponibilidad y su constante avance tecnológico la convierten en una de las alternativas más prometedoras para reducir la dependencia de combustibles fósiles. Utilizada de manera inteligente y complementada con almacenamiento energético, puede contribuir significativamente a un futuro más limpio y eficiente.")
    }
}

@Composable
private fun ContenidoHidroelectrica() {
    Column {
        DetalleTitulo("Energía hidroeléctrica: una fuente renovable que aprovecha la fuerza del agua")
        DetalleParrafo("La energía hidroeléctrica es una de las formas más tradicionales y eficientes de generar electricidad a partir de fuentes renovables. Aprovecha el movimiento del agua —ya sea por caídas naturales, ríos caudalosos o embalses— para producir energía limpia y estable. Hoy en día, sigue siendo fundamental para muchos países por su capacidad de generar grandes cantidades de electricidad sin emisiones directas.")

        DetalleTitulo("¿Qué es la energía hidroeléctrica?")
        DetalleParrafo("La energía hidroeléctrica es la electricidad que se obtiene aprovechando la energía mecánica del agua en movimiento.\nCuando el agua fluye desde un punto alto hacia uno más bajo, su fuerza puede usarse para mover turbinas y generar energía eléctrica.\n\nLos sistemas hidroeléctricos suelen incluir:\n- Embalses o represas, donde se almacena el agua.\n- Turbinas, que giran gracias a la fuerza del agua.\n- Generadores eléctricos, que transforman la energía mecánica en electricidad.\n- Canales o túneles, que dirigen el flujo de agua.\n\nA diferencia de los combustibles fósiles, el agua es parte del ciclo natural y no se consume durante el proceso.")

        DetalleTitulo("¿Cómo se produce energía a partir del agua?")
        DetalleParrafo("El proceso es sencillo pero muy eficiente:")

        DetalleItemNumerado("1. Acumulación del agua", "En una represa, el agua se almacena en un embalse. Esto crea una diferencia de altura que permite generar presión.")
        DetalleItemNumerado("2. Liberación controlada", "El agua fluye por tuberías especiales llamadas conductos forzados, donde adquiere mucha velocidad.")
        DetalleItemNumerado("3. Movimiento de turbinas", "La fuerza del agua hace girar turbinas enormes, transformando la energía del movimiento en energía mecánica.")
        DetalleItemNumerado("4. Generación eléctrica", "Las turbinas están conectadas a generadores que producen electricidad mediante inducción electromagnética.")
        DetalleItemNumerado("5. Integración a la red eléctrica", "La electricidad se envía a transformadores y luego a hogares, comercios e industrias.\n\nDespués de pasar por las turbinas, el agua se devuelve al cauce del río.")

        DetalleTitulo("Tipos de energía hidroeléctrica")
        DetalleParrafo("La energía hidroeléctrica puede generarse de distintas maneras:")
        DetalleCheck("Centrales de embalse", "Utilizan represas para almacenar grandes cantidades de agua.\nVentajas: permiten controlar el flujo y generar electricidad cuando se necesita.", true)
        DetalleCheck("Centrales de pasada", "Aprovechan el caudal natural de un río sin grandes embalses.\nVentajas: menor impacto ambiental y menor riesgo de inundaciones.", true)
        DetalleCheck("Microhidroelectricidad", "Pequeños sistemas que abastecen aldeas, zonas rurales o instalaciones aisladas.\nVentajas: bajo costo y fácil instalación.", true)

        DetalleTitulo("Ventajas de la energía hidroeléctrica")
        DetalleCheck("Renovable y limpia", "No genera emisiones directas ni consume combustibles.", true)
        DetalleCheck("Alta eficiencia", "Es una de las formas más eficientes de generar electricidad (hasta un 90%).", true)
        DetalleCheck("Estable y confiable", "Puede funcionar día y noche, a diferencia de otras energías como la solar o eólica.", true)
        DetalleCheck("Permite almacenar energía", "Los embalses actúan como “baterías naturales” cuando se libera o retiene agua.", true)
        DetalleCheck("Genera empleo y desarrollo local", "", true)

        DetalleTitulo("Desventajas y desafíos")
        DetalleCheck("Impacto ambiental y ecológico", "Las represas pueden alterar el cauce de ríos, afectar peces y modificar ecosistemas.", false)
        DetalleCheck("Desplazamiento de comunidades", "En algunos casos, los embalses requieren inundar zonas habitadas.", false)
        DetalleCheck("Dependencia del clima", "Periodos de sequía reducen la capacidad de generación.", false)
        DetalleCheck("Altos costos iniciales", "Construir una represa requiere grandes inversiones.", false)

        DetalleTitulo("Conclusión")
        DetalleParrafo("La energía hidroeléctrica es una de las bases de la generación renovable en muchos países. Su eficiencia, estabilidad y capacidad de generar grandes cantidades de electricidad la convierten en una herramienta clave para enfrentar el cambio climático y reducir la dependencia del petróleo o el carbón. Sin embargo, su implementación debe ser planificada cuidadosamente para minimizar impactos ambientales y sociales, garantizando que siga siendo una alternativa sostenible a largo plazo.")
    }
}

@Composable
private fun ContenidoGeotermica() {
    Column {
        DetalleTitulo("Energía geotérmica: el calor interno de la Tierra como fuente renovable")
        DetalleParrafo("La energía geotérmica es una fuente renovable que aprovecha el calor almacenado en el interior de la Tierra para producir electricidad y calefacción. Es una de las energías más estables, ya que el calor terrestre está siempre disponible, independientemente del clima o la hora del día. Por esta razón, representa una alternativa sólida para avanzar hacia sistemas energéticos sostenibles.")

        DetalleTitulo("¿Qué es la energía geotérmica?")
        DetalleParrafo("La energía geotérmica es aquella que proviene del calor natural del subsuelo. Este calor se origina principalmente por:\n- la desintegración de minerales radiactivos,\n- el calor remanente de la formación del planeta,\n- la actividad volcánica y tectónica.\n\nEste calor puede manifestarse de distintas maneras:\n- aguas termales,\n- géiseres,\n- fumarolas,\n- rocas calientes a diferentes profundidades.\n\nLa tecnología geotérmica permite aprovechar esta energía para usos domésticos, industriales y eléctricos.")

        DetalleTitulo("¿Cómo se obtiene energía a partir del calor terrestre?")
        DetalleParrafo("El proceso depende del tipo de instalación, pero en general sigue estos pasos:")
        DetalleItemNumerado("1. Perforación del subsuelo", "Se realizan pozos profundos para acceder a zonas donde el agua o el vapor están a altas temperaturas.")
        DetalleItemNumerado("2. Extracción del fluido caliente", "El agua caliente o el vapor suben a la superficie impulsados por la presión interna del suelo.")
        DetalleItemNumerado("3. Movimiento de turbinas", "El vapor mueve turbinas conectadas a generadores, convirtiendo la energía térmica en electricidad.")
        DetalleItemNumerado("4. Reinyección del agua", "El agua enfriada regresa al subsuelo para mantener la presión y asegurar que el proceso sea sostenible.")

        DetalleTitulo("Tipos de plantas geotérmicas")
        DetalleCheck("Plantas de vapor seco", "Usan directamente el vapor que proviene del subsuelo. Son las más antiguas y eficientes, pero requieren zonas geológicas específicas.", true)
        DetalleCheck("Plantas de vapor flash", "El agua muy caliente sube y al disminuir la presión se convierte en vapor, que impulsa la turbina.", true)
        DetalleCheck("Plantas de ciclo binario", "Utilizan un fluido secundario que se evapora con el calor del agua geotérmica. Son ideales para recursos de menor temperatura.", true)

        DetalleTitulo("Aplicaciones de la energía geotérmica")
        DetalleParrafo("Además de generar electricidad, la geotermia se usa en:\n- Calefacción y climatización mediante bombas de calor geotérmicas.\n- Sistemas de agua caliente sanitaria.\n- Invernaderos agrícolas, para mantener temperaturas estables.\n- Procesos industriales que requieren calor constante.\n- Centros turísticos, como termas y balnearios.")

        DetalleTitulo("Ventajas de la energía geotérmica")
        DetalleCheck("Renovable y constante", "No depende del clima ni del viento; está disponible 24/7.", true)
        DetalleCheck("Emisiones muy bajas", "Produce poca contaminación en comparación con combustibles fósiles.", true)
        DetalleCheck("Alta eficiencia", "Transforma el calor en electricidad con pérdidas mínimas.", true)
        DetalleCheck("Ocupa poco espacio", "Las plantas geotérmicas requieren menos terreno que otras energías renovables.", true)
        DetalleCheck("Útil para calefacción doméstica", "", true)

        DetalleTitulo("Desventajas y desafíos")
        DetalleCheck("Limitación geográfica", "Solo es viable en zonas con actividad volcánica o geológica favorable.", false)
        DetalleCheck("Riesgo de liberación de gases del subsuelo", "Pequeñas cantidades de CO₂ o azufre pueden escapar si no se controla.", false)
        DetalleCheck("Posibles micro-sismos", "La perforación o reinyección de agua puede generar movimientos sísmicos leves.", false)
        DetalleCheck("Altos costos iniciales", "La perforación y los estudios geológicos requieren inversiones grandes.", false)

        DetalleTitulo("Conclusión")
        DetalleParrafo("La energía geotérmica es una de las fuentes renovables más estables y confiables disponibles. Su capacidad para generar electricidad de manera continua, así como su aplicación en calefacción y procesos industriales, la convierten en una herramienta clave para reducir la dependencia de combustibles fósiles. Aunque su uso depende de condiciones geológicas específicas, cuando se implementa adecuadamente ofrece grandes beneficios ambientales y energéticos.")
    }
}

@Composable
private fun ContenidoMarina() {
    Column {
        DetalleTitulo(texto = "Energía marina: el poder del océano como fuente renovable")
        DetalleParrafo("La energía marina es una de las fuentes renovables menos conocidas, pero con un enorme potencial. Aprovecha el movimiento, la temperatura y las propiedades físicas del océano para generar electricidad limpia. Dado que el mar cubre más del 70% del planeta, representa una oportunidad significativa para diversificar las fuentes energéticas y avanzar hacia sistemas más sostenibles.")

        DetalleTitulo("¿Qué es la energía marina?")
        DetalleParrafo("La energía marina engloba todas las formas de energía que pueden obtenerse del movimiento y las características del mar. Esto incluye las olas, las mareas, las corrientes, la diferencia de temperatura entre capas de agua y hasta la salinidad. A diferencia de los combustibles fósiles, estas fuentes son renovables, constantes y no generan emisiones contaminantes durante su operación.")

        DetalleTitulo("¿Cómo se obtiene energía del mar?")
        DetalleParrafo("La energía marina no es una sola tecnología: son varias, dependiendo del fenómeno marino que se aprovecha. Las principales son:")

        DetalleItemNumerado("1. Energía mareomotriz", "Aprovecha el ascenso y descenso de las mareas, producido por la gravedad del Sol y la Luna. Se construyen presas o turbinas en estuarios y bahías donde las mareas son fuertes. Cuando el agua sube o baja, mueve las turbinas y genera electricidad. Es una fuente muy predecible, ya que las mareas siguen ciclos regulares.")
        DetalleItemNumerado("2. Energía undimotriz (de las olas)", "Se obtiene del movimiento de las olas, causado por el viento sobre la superficie del mar. Se usan boyas, plataformas o columnas oscilantes. El movimiento genera energía mecánica que luego se transforma en electricidad. Es una de las tecnologías más prometedoras por la fuerza constante de las olas en muchas costas.")
        DetalleItemNumerado("3. Energía de corrientes marinas", "Aprovecha el flujo natural de las corrientes oceánicas, como la corriente de Humboldt o la del Golfo. Se instalan turbinas similares a aerogeneradores, pero bajo el agua. Las corrientes son muy estables, lo que asegura un flujo energético constante.")
        DetalleItemNumerado("4. Energía térmica oceánica (OTEC)", "Se basa en la diferencia de temperatura entre las aguas superficiales (más cálidas) y las profundas (muy frías). Esta diferencia permite accionar un ciclo termodinámico para generar electricidad. Es especialmente viable en zonas tropicales.")
        DetalleItemNumerado("5. Energía osmótica", "Se obtiene del contraste entre el agua dulce de los ríos y el agua salada del mar. Se utilizan membranas especiales que generan presión. Esta presión mueve turbinas y se transforma en electricidad. Es una tecnología experimental, pero con gran potencial.")

        DetalleTitulo("Ventajas de la energía marina")
        DetalleCheck("Renovable y abundante", "Los océanos son enormes reservorios de energía natural.", true)
        DetalleCheck("Generación constante", "Las mareas, olas y corrientes son más predecibles que el viento o el sol.", true)
        DetalleCheck("Bajas emisiones", "Es una energía limpia durante toda su operación.", true)
        DetalleCheck("Puede complementar otros sistemas renovables", "Ideal para estabilizar redes eléctricas.", true)
        DetalleCheck("Aprovecha el potencial de zonas costeras", "", true)

        DetalleTitulo("Desventajas y desafíos")
        DetalleCheck("Tecnología aún en desarrollo", "Muchas soluciones marinas están en fase experimental o de pruebas.", false)
        DetalleCheck("Altos costos iniciales", "La construcción en el mar implica materiales resistentes y mantenimiento especializado.", false)
        DetalleCheck("Impacto en ecosistemas marinos", "Es necesario evitar afectar fauna, flora y rutas migratorias.", false)
        DetalleCheck("Condiciones extremas del océano", "Tormentas, corrosión y oleajes fuertes dificultan la operación.", false)

        DetalleTitulo("Conclusión")
        DetalleParrafo("La energía marina representa una de las fronteras más interesantes de las energías renovables. Su capacidad para aprovechar fenómenos naturales como mareas, olas y corrientes la convierte en una alternativa limpia y altamente predecible. Aunque aún enfrenta desafíos tecnológicos y económicos, su desarrollo podría contribuir significativamente a diversificar la matriz energética y reducir la dependencia de combustibles fósiles.")
    }
}

// --- Funciones Reutilizables para el Detalle ---

@Composable
private fun DetalleTitulo(texto: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = texto, style = typography.titleLarge, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun DetalleParrafo(texto: String) {
    Text(texto, style = typography.bodyLarge, lineHeight = 24.sp)
    Spacer(modifier = Modifier.height(12.dp))
}

@Composable
private fun DetalleItemNumerado(titulo: String, texto: String) {
    Column(modifier = Modifier.padding(bottom = 8.dp, start = 8.dp)) {
        Text(titulo, fontWeight = FontWeight.Bold, style = typography.bodyLarge)
        Text(texto, modifier = Modifier.padding(start = 8.dp))
    }
}

@Composable
private fun DetalleCheck(titulo: String, descripcion: String, esVentaja: Boolean) {
    Row(modifier = Modifier.padding(start = 8.dp, bottom = 4.dp), verticalAlignment = Alignment.Top) {
        Text(if (esVentaja) "✔️" else "❗", fontSize = 18.sp)
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(titulo, fontWeight = FontWeight.Bold)
            if (descripcion.isNotEmpty()) {
                Text(descripcion, style = typography.bodySmall)
            }
        }
    }
}
