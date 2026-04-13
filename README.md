# FileDeleter - Minecraft Bukkit Plugin

Jednoduchý a lehký utility plugin pro Minecraft servery (Bukkit/Spigot/Paper), který slouží k automatickému promazávání specifických datových souborů v přesně stanovený čas. 

Tento plugin byl původně navržen pro automatické odstraňování souboru `CL.data` z pluginu CommandLimiter.

## 🚀 Hlavní funkce

- **Automatizované mazání:** Plugin běží na pozadí a nevyžaduje žádný manuální zásah administrátora.
- **Plánovač úloh (Scheduler):** Využívá nativní `BukkitRunnable`, který každou minutu kontroluje aktuální systémový čas serveru.
- **Přesné načasování:** Jakmile interní hodiny dosáhnou času **23:50**, plugin provede smazání cílového souboru.
- **Logování do konzole:** Administrátor je vždy informován v konzoli o výsledku (zda byl soubor úspěšně smazán, zda k němu chybí přístup, nebo zda vůbec neexistoval).

## ⚙️ Technické detaily

V aktuální verzi jsou hodnoty nastaveny pevně (hardcoded) přímo ve zdrojovém kódu:
- **Cílový soubor:** `plugins/CommandLimiter/CL.data`
- **Čas smazání:** 23:50 (lokálního času serveru)
- **Frekvence kontroly:** Každých 60 sekund (1200 ticků)

*Pro změnu času nebo cesty k souboru je v této verzi nutné upravit zdrojový kód (`Filedeleter.java`) a plugin znovu zkompilovat.*

## 🛠 Instalace

1. Stáhněte nebo zkompilujte soubor `Filedeleter.jar`.
2. Vložte soubor do složky `plugins/` na vašem Minecraft serveru.
3. Restartujte server (nebo použijte Plugman). Plugin začne okamžitě běžet na pozadí.

## ⚠️ Upozornění

Ujistěte se, že proces Minecraft serveru má dostatečná oprávnění (čtení/zápis/mazání) ke složce a souboru, který se snaží odstranit. V opačném případě plugin vyhodí v konzoli varování.

---
*Tento plugin je ideální pro pravidelnou noční údržbu dočasných dat nebo limitů jiných pluginů před ranním restartem serveru.*
