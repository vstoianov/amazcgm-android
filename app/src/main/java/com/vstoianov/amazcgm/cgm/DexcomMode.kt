package com.vstoianov.amazcgm.cgm

/**
 * How the watch pairs with a Dexcom ONE+ / G7, sent as `mode` in the JSON.
 *
 * The sensor keeps one pairing per slot. [COEXIST] uses the smart-watch slot,
 * so the Dexcom app keeps the phone slot. [PRIMARY] uses the phone slot and
 * replaces the Dexcom app. A watch that does not know the field uses [COEXIST].
 */
enum class DexcomMode(val json: String) {
    COEXIST("coexist"),
    PRIMARY("primary");

    companion object {
        val DEFAULT = COEXIST

        fun of(value: String?): DexcomMode =
            entries.firstOrNull { it.json.equals(value?.trim(), ignoreCase = true) } ?: DEFAULT
    }
}
