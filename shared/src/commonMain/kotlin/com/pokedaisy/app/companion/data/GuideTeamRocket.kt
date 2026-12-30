package com.pokedaisy.app.companion.data

/**
 * Pokémon Team Rocket Edition: Dragonsden Version's guide: HERE's wild Pokémon, read from its ROM
 * (GUIDE_TABLES_TEAM_ROCKET). No NEXT BOSS or area data yet: its story is its own (you play a Team Rocket recruit), so
 * which leader comes next isn't the badge order, and its maps' scripts haven't been read.
 */
internal val GUIDE_TEAM_ROCKET = GameGuide(
    verified = false,
    pages = listOf(
        page(
            "TIPS",
            section(
                "THIS GUIDE",
                entry(
                    "Where does this guide come from?",
                    "HERE lists the wild POKéMON of the place you're in, read from the game itself.",
                ),
                entry(
                    "Why is there no NEXT BOSS page?",
                    "In this game you play for Team Rocket and its story takes you around in its own order, so there's " +
                        "no one boss to show next yet.",
                ),
            ),
        ),
    ),
)

/**
 * Pokémon Team Rocket Edition 2026 v3.1 (official Spanish ROM, and the v3.1 builds):
 * HERE's wild Pokémon (GUIDE_TABLES_TEAM_ROCKET_V3_1) and its 110 story bosses, in Spanish,
 * from Kanto and Johto through the DLC and Hoenn seasons (their levels come from the ROM's
 * trainer parties, up to MAX_LEVEL 150). Boss names and missions follow the official Spanish
 * guide pack; the story order is the game's own, not badge order.
 */
internal val GUIDE_TEAM_ROCKET_V3_1 = GameGuide(
    verified = false,
    pages = listOf(
        page(
            "TIPS",
            section(
                "ESTA GUÍA",
                entry(
                    "¿De dónde sale esta guía?",
                    "La pestaña AQUÍ muestra los POKéMON salvajes del lugar en el que estás, leídos directamente " +
                        "de la ROM. La lista de jefes y sus equipos también se lee de la ROM.",
                ),
                entry(
                    "¿Qué muestra PRÓXIMO JEFE?",
                    "El siguiente jefe de la historia de Pokémon Team Rocket Edition 2026 v3.1, desde Kanto y " +
                        "Johto hasta el DLC y las temporadas de Hoenn. El orden es el de la historia del juego, no el " +
                        "de las medallas.",
                ),
                entry(
                    "¿Cómo funciona el límite de nivel?",
                    "El límite de nivel sigue al siguiente jefe (o a la Liga, cuando corresponde) y tiene en cuenta " +
                        "las temporadas DLC y Hoenn. El nivel máximo del juego es 150.",
                ),
                entry(
                    "¿La guía destripa la historia?",
                    "No: con SPOILERS en HIDE solo se muestra el siguiente jefe; la lista y los equipos de los jefes " +
                        "se leen de la ROM y se actualizan solos.",
                ),
            ),
        ),
        page(
            "GUÍA ÚTIL",
            section(
                "PROGRESIÓN Y MISIONES",
                entry(
                    "No puedo volver a entrar a la Base Rocket Profunda",
                    "Interactúa con el ordenador de Protón.",
                ),
                entry(
                    "No sé cómo avanzar en las Islas Sete",
                    "1) Habla con Zeus en Isla Cuarta. 2) Habla con Magno al entrar en el Mt. Ascuas (norte de la " +
                        "Isla Prima). 3) Habla con Aquiles al sur del Valle Ruinas (sur de la Isla Exta). 4) Avisa a " +
                        "Zeus en la Cueva Cambiante (norte de la Isla Exta). 5) Completa el evento del interior del " +
                        "Mt. Ascuas.",
                ),
                entry(
                    "¿Cómo entro al Culto Lavanda?",
                    "La entrada antigua ya no existe. Habla con Agatha en la Torre Pokémon y sigue la escena de la " +
                        "tumba; después ve a la casa del inspector de motes e interactúa con el mapa.",
                ),
                entry(
                    "¿Cómo consigo Cascada?",
                    "Se obtiene en las Islas Remolino de Johto. La cascada de la Cueva Glaciada es una secundaria " +
                        "que se completa más adelante.",
                ),
                entry(
                    "DLC: no puedo seguir después de las primeras misiones",
                    "Completa al 100% las tres misiones para que Giovanni te llame a su despacho: Lago (derrota a " +
                        "Zafiro y a Akueria), Vías (derrota a Pegaso y a Zapdos-P) y Ruta 47 (derrota al maestro Dun " +
                        "y vuelve a la casa de Eusine en Orquídea para ver la escena de Tristana).",
                ),
            ),
            section(
                "FARMEO Y RECURSOS",
                entry(
                    "Dinero",
                    "La Moneda Amuleto se obtiene al derrotar al Ayudante de Oak en la Ruta 16. Las misiones dan " +
                        "buenas recompensas; desde Archi7 conviene combatir contra Frank y robarle la Pepita o " +
                        "Maxipepita a su Nidoqueen.",
                ),
                entry(
                    "Experiencia",
                    "En las tiendas Rocket se venden caramelos que suben un nivel dentro de una franja. En la sala " +
                        "de entrenamiento hay 6 Chansey al nv. 50 (desde Calle Victoria), 6 Blissey al nv. 75 (al " +
                        "terminar Johto) y 6 Blissey al nv. 90 (al terminar el DLC).",
                ),
                entry(
                    "Repartir Experiencia",
                    "Se consigue tras la primera misión: cae de la Cónsul cuando se la llevan a la Cueva Perdida.",
                ),
                entry(
                    "Vitaminas y EVs",
                    "Se venden desde la Base Profunda por 3000¥. Las vitaminas permiten subir hasta 250 EVs.",
                ),
                entry(
                    "Movimientos huevo",
                    "En la Sala para Ejecutivos, al sur de la Base Profunda. Se desbloquea tras la misión de Zapdos " +
                        "en la Central Energía y cuesta 5000¥ por movimiento.",
                ),
                entry(
                    "Recordar movimientos",
                    "Hay dos recuerdamovimientos: la Casa de Isla Secunda (Archi7) y Pueblo Azalea (Johto); piden " +
                        "una Mini Seta. En Johto se compran sin límite en la tienda al oeste de la Ruta 45.",
                ),
                entry(
                    "Mentas y bayas para naturalezas/EVs",
                    "Se obtienen al terminar la secundaria del Cazabichos de Ciudad Plateada y se renuevan con cada " +
                        "misión principal. Las mentas que no uses se venden a 10000¥.",
                ),
                entry(
                    "IVs perfectos",
                    "Tras la 5.ª medalla de Johto se abre el P2 de la Base de esa región: puedes volver perfecto " +
                        "(31 IVs en todo) a cualquier POKéMON por 100000¥.",
                ),
                entry(
                    "Huevo Suerte y Fuerte Vínculo",
                    "El Huevo Suerte no se puede obtener (rompería la progresión). Solo existe un Fuerte Vínculo, el " +
                        "del protagonista.",
                ),
                entry(
                    "Más Piedras Rocket y Máster Ball",
                    "Sí: desde la apertura de la Torre Radio Lavanda se venden en el noveno piso por 2,5 millones y " +
                        "300 000¥ respectivamente.",
                ),
            ),
        ),
        page(
            "LICENCIA Y CRÉDITOS",
            section(
                "POKEDAISY",
                entry(
                    "Based on PokeDaisy by Lidor Itzhari - https://pokedaisy.com",
                    "PokeDaisy es software libre bajo la GNU GPL v3 con el término adicional de atribución de la " +
                        "sección 7(b). Esta es una versión modificada no oficial (fork) para Pokémon Team Rocket " +
                        "Edition 2026 (Español) v3.1. No está afiliada ni respaldada por PokeDaisy, Lidor Itzhari ni " +
                        "por los autores de TRE.",
                ),
                entry(
                    "Código fuente de esta versión modificada",
                    "Disponible en https://github.com/billybobwell4305-arch/Pokedaisy bajo la misma licencia GNU GPL " +
                        "v3 y su término adicional. Esta app no incluye ROMs ni ROMs parcheadas.",
                ),
                entry(
                    "Pokémon Team Rocket Edition",
                    "Pokémon Team Rocket Edition: Dragonsden Version es obra de Dragonsden y sus colaboradores. " +
                        "Para jugar necesitas tu propia ROM legal; la versión oficial en español v3.1 tiene SHA-1 " +
                        "32d9e438ab791a0477fffe9f1cca750cab5a4a80.",
                ),
                entry(
                    "Otros componentes",
                    "PokeDaisy y esta versión usan mGBA, melonDS, rcheevos, fuentes, shaders y otras librerías con " +
                        "sus propias licencias. Consulta NOTICE y la pantalla LICENCIAS de la app.",
                ),
            ),
        ),
    ),
    bosses = listOf(
        Boss("RIVAL ANDRA (1er encuentro)", "ISLA INTA", 4929) { 2 },
        Boss("CÓNSUL SELPHY", "ISLA INTA", 4930) { 3 },
        Boss("RIVAL ANDRA (2do encuentro)", "VÍA SUBTERRÁNEA - CIUDAD CARMÍN", 4931) { 4 },
        Boss("ALTO RANGO FRANK (1er encuentro)", "MT. MOON - MISIÓN FÓSILES", 4936) { 9 },
        Boss("COLECCIONISTA BILL (1er encuentro)", "CASA DE BILL - MISIÓN PATENTE TELETRANSPORTE", 4940) { 13 },
        Boss("AZUL (1er encuentro)", "SS. ANNE - MISIÓN FRASCO CAPITÁN BARCO", 5354) { 427 },
        Boss("CAPITÁN EDWARD (1er encuentro)", "SS. ANNE - MISIÓN FRASCO CAPITÁN BARCO", 5355) { 428 },
        Boss("ANDRA (3er encuentro)", "RUTA 10", 4941) { 14 },
        Boss("ENTRENADORA GUAY VERO", "TÚNEL ROCA - MISIÓN KANGASKHAN PERDIDO", 4944) { 17 },
        Boss("CIENTÍFICO MIGUEL (2do encuentro)", "TÚNEL ROCA - MISIÓN KANGASKHAN PERDIDO", 4945) { 18 },
        Boss("CRIAPOKÉMON FUJI", "TORRE POKÉMON - MISIÓN FUJI Y PROTÓN", 4946) { 19 },
        Boss("CULTISTA 'M'", "TORRE POKÉMON - MISIÓN FUJI Y PROTÓN", 4948) { 21 },
        Boss("MAROGHOST", "TORRE POKÉMON - MISIÓN FUJI Y PROTÓN", 4947) { 20 },
        Boss("EJECUTIVO ROCKET FRANK", "BASE ROCKET PROFUNDA", 5937) { 1010 },
        Boss("ANDRA (4to encuentro)", "BASE ROCKET PROFUNDA", 4955) { 28 },
        Boss("CIENTÍFICO MIGUEL (3er encuentro)", "MUSEO PLATEADA - CAMINO A PUEBLO PALETA", 4956) { 29 },
        Boss("DALIA (1er encuentro)", "LABORATORIO OAK", 4959) { 32 },
        Boss("AZUL (2do encuentro)", "RUTA 13 - MISIÓN ARTICUNO", 5254) { 327 },
        Boss("BRUNO (1er encuentro)", "RUTA 16 - MISIÓN ARTICUNO", 4971) { 44 },
        Boss("ARTICUNO", "ISLAS ESPUMA - MISIÓN ARTICUNO", 4973) { 46 },
        Boss("ZAPDOS", "CENTRAL ENERGÍA - MISIÓN ZAPDOS", 4972) { 45 },
        Boss("SURGE (1er encuentro)", "CENTRAL ENERGÍA - MISIÓN ZAPDOS", 4961) { 34 },
        Boss("ANDRA (5to encuentro)", "CIUDAD AZAFRÁN - MISIÓN SILPH S.A.", 4974) { 47 },
        Boss("TRABAJADOR SILPH", "CIUDAD AZAFRÁN - MISIÓN SILPH S.A.", 4976) { 49 },
        Boss("PRESIDENTE SILPH (1er encuentro)", "CIUDAD AZAFRÁN - MISIÓN SILPH S.A.", 5736) { 809 },
        Boss("COLECCIONISTA BILL (2do encuentro)", "CIUDAD AZAFRÁN - MISIÓN SILPH S.A.", 4975) { 48 },
        Boss("BROCK", "LÍDERES DE GIMNASIO - ASALTO A LA LIGA", 5342) { 415 },
        Boss("MISTY", "LÍDERES DE GIMNASIO - ASALTO A LA LIGA", 5343) { 416 },
        Boss("SURGE", "LÍDERES DE GIMNASIO - ASALTO A LA LIGA", 5344) { 417 },
        Boss("ERIKA", "LÍDERES DE GIMNASIO - ASALTO A LA LIGA", 5345) { 418 },
        Boss("KOGA", "LÍDERES DE GIMNASIO - ASALTO A LA LIGA", 5346) { 419 },
        Boss("SABRINA", "LÍDERES DE GIMNASIO - ASALTO A LA LIGA", 5348) { 421 },
        Boss("BLAINE", "LÍDERES DE GIMNASIO - ASALTO A LA LIGA", 5347) { 420 },
        Boss("EJECUTIVO ROCKET PROTÓN", "GIMNASIO CIUDAD VERDE - ÚLTIMA MEDALLA", 5291) { 364 },
        Boss("ADMINISTRADOR ROCKET PETREL", "GIMNASIO CIUDAD VERDE - ÚLTIMA MEDALLA", 5292) { 365 },
        Boss("ADMINISTRADOR JEFE ROCKET ATLAS", "GIMNASIO CIUDAD VERDE - ÚLTIMA MEDALLA", 5667) { 740 },
        Boss("AZUL", "CALLE VICTORIA", 5294) { 367 },
        Boss("RIVAL ANDRA", "CALLE VICTORIA", 5293) { 366 },
        Boss("ALTO MANDO LORELEI", "LIGA POKÉMON DE KANTO", 5747) { 820 },
        Boss("ALTO MANDO BRUNO", "LIGA POKÉMON DE KANTO", 5339) { 412 },
        Boss("ALTO MANDO AGATHA", "LIGA POKÉMON DE KANTO", 5340) { 413 },
        Boss("ALTO MANDO LANCE (1er encuentro)", "LIGA POKÉMON DE KANTO", 5341) { 414 },
        Boss("CAMPEÓN ROJO", "LIGA POKÉMON DE KANTO", 5668) { 741 },
        Boss("EMPERADOR LANCE", "LIGA POKÉMON DE KANTO", 5669) { 742 },
        Boss("AZUL", "REGRESO A ISLA INTA", 5441) { 514 },
        Boss("RIVAL ANDRA", "EXPLORACIÓN ISLA SÉTIMA", 4986) { 59 },
        Boss("VIAJERO ZEUS", "CUEVA CAMBIANTE ISLA EXTA", 5009) { 82 },
        Boss("ADMINISTRADOR MAGMA TATIANO", "MT. ASCUAS - EQUIPO MAGMA", 5012) { 85 },
        Boss("LÍDER MAGMA MAGNO", "MT. ASCUAS - EQUIPO MAGMA", 5000) { 73 },
        Boss("ALMIRANTE TOLO", "CUEVA PUNTEADA - EQUIPO AQUA", 5013) { 86 },
        Boss("LÍDER AQUA AQUILES", "CUEVA PUNTEADA - EQUIPO AQUA", 4999) { 72 },
        Boss("CIENTÍFICO MIGUEL", "SILPH S.A. - PISOS SUBTERRÁNEOS", 4994) { 67 },
        Boss("COLECCIONISTA BILL", "SILPH S.A. - PISOS SUBTERRÁNEOS", 5367) { 440 },
        Boss("LÍDER SECTA LAIREB", "CULTO PUEBLO LAVANDA", 5368) { 441 },
        Boss("LEGENDARIO LUGIA", "ROCA OMBLIGO", 4960) { 33 },
        Boss("TEAM ROCKET LÍDER GIOVANNI", "DESPACHO DE GIOVANNI - BASE PROFUNDA", 5014) { 87 },
        Boss("LÍDER GIMNASIO BLAINE", "MANSIÓN CANELA, CARA OCULTA", 4978) { 51 },
        Boss("INVESTIGADOR PKMN OAK", "MANSIÓN CANELA, CARA OCULTA", 4977) { 50 },
        Boss("MAESTRO TORRE BELLSPROUT", "CIUDAD MALVA", 5561) { 634 },
        Boss("LÍDER MALVA PEGASO", "CIUDAD MALVA", 5001) { 74 },
        Boss("PROFESOR ELM", "CUEVA UNIÓN", 5660) { 733 },
        Boss("POKEMANÍACO LOUIS", "POZO SLOWPOKE", 5617) { 690 },
        Boss("LÍDER GIMNASIO AZALEA CÉSAR", "PUEBLO AZALEA", 5002) { 75 },
        Boss("LÍDER GIMNASIO TRIGAL VALERIA", "CIUDAD TRIGAL", 5008) { 81 },
        Boss("CHICA KIMONO KOUME", "CIUDAD IRIS", 5673) { 746 },
        Boss("VIAJERO ZEUS", "CIUDAD IRIS - TORRE QUEMADA", 5010) { 83 },
        Boss("FARERO KEPLER", "CIUDAD OLIVO - FARO", 5679) { 752 },
        Boss("LÍDER GIMNASIO OLIVO CROM", "CIUDAD OLIVO - GIMNASIO", 5007) { 80 },
        Boss("CAPITÁN BARCO", "CIUDAD OLIVO - BARCO", 5654) { 727 },
        Boss("LÍDER ORQUÍDEA ANÍBAL", "CIUDAD ORQUÍDEA - GIMNASIO", 5004) { 77 },
        Boss("RIVAL ANDRA", "MONTE PLATEADO - RUTA 28", 5366) { 439 },
        Boss("ENTRENADOR ROJO", "MONTE PLATEADO - INTERIOR CUEVA", 5659) { 732 },
        Boss("EX ALTO MANDO AGATHA", "CIUDAD IRIS - TORRE CAMPANA", 5703) { 776 },
        Boss("LÍDER IRIS JADEN", "CIUDAD IRIS - TORRE CAMPANA", 5005) { 78 },
        Boss("VIAJERO ZEUS", "CIUDAD IRIS - TORRE CAMPANA", 5011) { 84 },
        Boss("LÍDER CAOBA FREDO", "PUEBLO CAOBA - GIMNASIO", 5006) { 79 },
        Boss("CAMPEÓN TESELIA MIRTO", "RUTA 44", 4979) { 52 },
        Boss("LÍDER SECTA LAIREB", "CULTO PUEBLO LAVANDA", 5709) { 782 },
        Boss("LÍDER ENDRINO M.DRAGÓN", "CIUDAD ENDRINO - GUARIDA DRAGÓN", 5003) { 76 },
        Boss("HO-OH PRIMIGENIO", "RUINAS ALFA - CÁMARAS SELLADAS", 5710) { 783 },
        Boss("LUGIA PRIMIGENIO", "RUINAS ALFA - CÁMARAS SELLADAS", 5711) { 784 },
        Boss("ZEUS (4.ª vez)", "RUINAS ALFA - CÁMARAS SELLADAS", 5705) { 778 },
        Boss("REY UNOWN", "RUINAS ALFA - CÁMARAS SELLADAS", 5712) { 785 },
        Boss("DIOS LAIREB", "RUINAS ALFA - CÁMARAS SELLADAS", 5704) { 777 },
        Boss("ADMINISTRADOR DEVON ZAFIRO", "MISIÓN 1 - LAGO FURIA", 5785) { 858 },
        Boss("LEGENDARIO LAGO", "MISIÓN 1 - LAGO FURIA", 5921) { 994 },
        Boss("LÍDER MALVA PEGASO", "MISIÓN 2 - VÍAS TREN", 5790) { 863 },
        Boss("AVE SAGRADA", "MISIÓN 2 - VÍAS TREN", 5936) { 1009 },
        Boss("VIAJERO EUSINE", "MISIÓN 3 - RUTA 47", 5746) { 819 },
        Boss("DRAGÓN SAGRADO", "MISIÓN 3 - RUTA 47", 5922) { 995 },
        Boss("RIVAL ANDRA", "MISIÓN 3 - RUTA 47", 5338) { 411 },
        Boss("GRAN MAESTRO TORRE DUN", "INTERIOR TORRE DUN", 5802) { 875 },
        Boss("ADMINISTRADOR DEVON RUBÍ", "MISIÓN 4 - BASE HOENN", 5789) { 862 },
        Boss("ADMINISTRADOR JEFE ROCKET ATLAS", "MISIÓN 6 - NEO CENTRAL ENERGÍA", 4965) { 38 },
        Boss("ZAPDOS PRIMIGENIO", "MISIÓN 6 - NEO CENTRAL ENERGÍA", 6016) { 1089 },
        Boss("LT. SURGE EXPLOSIVOS", "MISIÓN 7 - SUBTERRÁNEOS KANTO", 5981) { 1054 },
        Boss("LÍDER FUCSIA KOGA", "FINAL MISIÓN SUBTERRÁNEOS", 5980) { 1053 },
        Boss("ADMINISTRADOR PETREL", "FINAL MISIÓN SUBTERRÁNEOS", 5979) { 1052 },
        Boss("VIAJERO EUSINE", "MISIÓN 8 - CEMENTERIO PUEBLO LAVANDA", 5861) { 934 },
        Boss("ENTRENADOR AZUL", "MISIÓN 8 - CEMENTERIO PUEBLO LAVANDA", 5824) { 897 },
        Boss("GHOST PRIMIGENIO", "MISIÓN 8 - CEMENTERIO PUEBLO LAVANDA", 5930) { 1003 },
        Boss("COLECCIONISTA BILL", "MISIÓN 9 - TORRE RADIO LAVANDA", 5745) { 818 },
        Boss("CIENTÍFICO MIGUEL", "MISIÓN 9 - TORRE RADIO LAVANDA", 5744) { 817 },
        Boss("MEWTWO ARMADURA", "MISIÓN 9 - TORRE RADIO LAVANDA", 5931) { 1004 },
        Boss("TEAM ROCKET LÍDER GIOVANNI", "MISIÓN 9 - TORRE RADIO LAVANDA", 5742) { 815 },
        Boss("LÍDER LAVACALDA CANDELA", "MISIÓN 1 - MONTE CENIZO", 5794) { 867 },
        Boss("LÍDER MALVALONA ERICO", "MISIÓN 2 - CIUDAD MALVALONA", 5793) { 866 },
        Boss("LÍDER AZULIZA MARCIAL", "MISIÓN 4 - PUEBLO AZULIZA", 5792) { 865 },
        Boss("LÍDER ARBORADA ALANA", "MISIÓN 6 - CIUDAD ARBORADA", 5796) { 869 },
        Boss("LÍDERES VITO Y LETI (COMBATE DOBLE)", "MISIÓN 7 - CALAGUA Y ALGARIA", 5797) { 870 },
    ),
)
