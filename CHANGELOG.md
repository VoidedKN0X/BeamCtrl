# Changelog

What changed in each BeamCtrl release. Every release on the [Releases page](https://github.com/VoidedKN0X/BeamCtrl/releases) also lists the exact changes in that build.

To publish a new version: bump `versionCode` and `versionName` in `app/build.gradle.kts`, add a section here, and push to `main`. Pushes without a version bump only build; they don't make a release.

## v0.17.6 (2027-01-01)

Checked before this release was published, with builds shrunk like the released one, without internet, and without a crash. **On a Samsung Galaxy S9:** updated from 0.17.5 with the app lock on, where a wrong PIN was refused and the right one opened the app; a new PIN, with Back tapped twice while it was being saved; the lock off and on again, with restarts; a remote with a button made by hand; a frequency and a temperature with a point, which were refused in words, and whole ones, which were kept after a restart; nine settings changed, kept as well; and a panel that fills the screen on its side, when to lock again, in six text sizes on its side and in three upright: opened, an entry tapped, scrolled to its last line and closed with Back. **Not tried:** sending to a real device, and a real fingerprint; nothing in them changed.

### Fixed
- **A panel that fills almost the whole screen reacts to taps.** In two of the Ctrl apps, such a panel took no tap and didn't close with Back, with the phone on its side or with large text. BeamCtrl has the same kind of panel; a narrow strip above it stays free now.
- **The carrier frequency and the temperature of a button stay as you type them.** A point was left out before, so that 1.5 became 15. Saving says when a value can't be used.

## v0.17.5 (2026-12-31)

Checked before this release was published, with test copies that can't use the network, on devices without an infrared sender, and without a crash of BeamCtrl. **On a Samsung Galaxy S9,** with copies shrunk like the released one: updated from 0.17.4 with the app lock on, where the PIN was kept and a wrong one refused; a new PIN; the app lock turned off and on again, each with a restart; the lock page on its side in German at the largest text. **On an Android emulator,** with copies that can be measured: something typed in the lowest field of every page, panel and question with a field, upright and on its side; buttons made with six kinds of code, and an address that is too large for its protocol refused with the reason; a remote with a room, a new name and an air conditioner's setting; a macro with two steps and a pause; every switch of the settings; a remote imported from a Flipper file and one saved as such a file. All of it was still there after the app was closed and opened again. A backup with three remotes (every kind of code, a room, an air conditioner's setting) and a macro was restored over another remote and again into an empty app: every remote, button, setting and macro was the same as before. With a pretended sender: quick taps on "One degree warmer", with one of them refused, a macro and the sleep timer, where "Last setting sent" showed what had been sent. **Not tried:** sending to a real device, and a real finger.

### Fixed
- **A button's code can be read while you type it.** The lowest field of the page to add or change a button was hidden by the keyboard.
- **Searching the library on a phone on its side.** The search field stood behind the keyboard, so that you couldn't see what you typed. The page's title makes way now while the keyboard is open.
- With the keyboard open on a phone on its side, the buttons of a question come right after its field, one swipe away. They stood behind the keyboard.
- "Last setting sent" of an air conditioner only changes when the setting was really sent. On a phone without an infrared sender, or when the phone refused to send, it said "Sent at" all the same. A setting sent by the sleep timer counts now too.

## v0.17.4 (2026-12-30)

Checked before this release was published, with test copies that can't use the network, on devices without an infrared sender, and without a crash of BeamCtrl. **On a Samsung Galaxy S9,** with copies shrunk like the released one: updated from 0.17.3 with the app lock on, where the PIN was kept; the app lock turned off and on again, each with a restart; the page of remotes at the largest text upright, and on its side at the largest and at the normal text. **On an Android emulator,** with copies that measure every page, filled with remotes from the library, two TV brands, a macro with two steps and "Find my TV": German and French at the largest text upright, German on its side at the largest and at the normal text, with the menus, lists and questions of a remote, of a button and of a macro open. **Not tried:** sending to a real device, and a real finger.

### Fixed
- **With large text or the phone on its side, a remote's menu and the layout list scroll to their last row.**
- With large text, names of remotes, buttons and settings get more lines instead of ending in dots. While you change a remote, "Done" is a check mark there, so that its name can be read. The test buttons of a TV brand stand on two lines where their names need the room.
- With the phone on its side, or with large text, a question uses more of the screen and scrolls as a whole, so that a long one can be read to its end. Buttons that don't fit beside each other stand under each other.
- The bars at the top and bottom of the screen keep readable icons while a list or menu is open.

## v0.17.3 (2026-12-27)

Checked before this release was published. On a Samsung Galaxy S9 with a build like the released one: updated from 0.17.2 with the app lock on, where the PIN and the settings were kept and a wrong PIN was refused; Back pressed twice while a new PIN was being saved; the lock turned off, and on again after a restart; the PIN page on its side in German at the largest text, also turned in the middle of a PIN; a backup and a single remote saved to a file and taken back. On the same phone with a test build: a backup saved after Android had ended BeamCtrl behind its file page, and the same with settings that can't be read, where no file was written and an earlier one stayed as it was. On an Android emulator with a test build: a Flipper file saved after Android had ended BeamCtrl behind its file page; damaged settings with "Try again" and "Start over"; a damaged lock file, where the PIN still worked, and its copy damaged as well, where BeamCtrl stayed locked; a setting that couldn't be saved; a pretended fingerprint in Android's own prompt, where the switch asked for the PIN first; and "Forgot PIN?" with a real screen lock, which changed nothing until the screen lock was given and then left BeamCtrl empty.

**Not tried:** a real finger, "Forgot PIN?" on a phone with a screen lock, a phone with full storage, and sending infrared, because neither device has a transmitter.

### Changed
- **Turning on fingerprint unlock asks for your PIN first.** That way nobody can add their own finger while the app happens to be open. If it is on already, nothing changes.

### Fixed
- A setting that can't be saved, for example because the phone's storage is full, says so. Before, the switch only jumped back.
- Turning the lock off is refused when the app locks at that same moment.
- Back and Cancel no longer leave a PIN page while your PIN is being checked or saved. The page says "Saving…" meanwhile.
- The PIN keys no longer move when a longer message comes or goes.
- After a wrong PIN, some of the keys you had pressed lost their background.
- With the phone on its side, the PIN keys were below the edge of the screen. They now stand beside the dots.
- When your settings can't be read, saving them to a file leaves no empty file behind. When Android ended BeamCtrl while you chose the place for a Flipper file, the file is written whole, or BeamCtrl says that it couldn't be exported. The old way could leave it empty without a word; that was found by reading the code, not seen.
- In Settings, the icons beside the switches stand on the same tile as the other icons.

## v0.17.2 (2026-12-25)

Checked before this release was published, on a Samsung Galaxy S9 with test builds shrunk like the released ones, made-up remotes and macros, and stand-ins for a busy and a lost key and for the fingerprint, without internet and without a crash: updating from 0.17.1 with the app lock on, where remotes and macros stayed; turning the lock off and on again; a busy key, which was said, and the remotes were back once it worked; a lost key, which was said, with "Start empty" as a choice, and the old remotes and macros joined the new ones when the key worked again; the way back in with a fingerprint when the PIN's key was lost; damaged settings, which 0.17.1 silently replaced by the standard ones and this version says and keeps, with "Try again" and "Start over"; a damaged lock file, where the PIN still worked; and "Forgot PIN?" to the end. **Only in automatic tests:** a full storage, a lock that can't be turned off or reset because nothing can be saved, and both lock files damaged. **Not tried:** sending infrared, the sleep timer, a phone that really lost its keys and a real fingerprint.

### Fixed
- **Your PIN works again after a phone update that broke its key.** Some phones lose the key behind the PIN when the system is updated, and then refuse the right PIN. BeamCtrl now says so, and lets you in with your fingerprint or by resetting the lock with your phone's screen lock. What the app keeps stays.
- **Remotes and macros after a phone update.** Some phones lose the key that encrypts them when the system is updated. The key is now kept in a way that doesn't depend on the phone's separate security chip; a key that still works moves over by itself.
- **"Start empty" keeps what can't be opened, and brings it back** by itself if the key ever works again: the old remotes and macros then join the new ones. What was encrypted only with a key that is really lost can't be recovered, also not by an app update; a backup can be restored.
- **When the phone's secure storage is only busy for a moment,** the app tries again by itself. "Start empty" is only offered when the key is lost, or after trying again didn't help. The sleep timer waits for it too, and is no longer forgotten when that happens right after the phone restarts.
- **Changes that can't be encrypted now are saved later.** The app keeps trying while it is open. It no longer goes on with an unencrypted file from an old version; that file is still read, and encrypted as soon as possible.
- **A damaged settings file no longer silently turns your settings back to the standard ones.** BeamCtrl now says that it can't read them, with "Try again" and "Start over", and changes nothing meanwhile. Until then "Hide in screenshots" and "Hide in recent apps" are on.
- **A save that can't be put in its place no longer removes the copy that was there.**
- Turning the app lock off only counts once that is saved. When it can't be, the lock stays on, your PIN keeps working and BeamCtrl says so.

## v0.17.1 (2026-12-23)

Seen on a Galaxy S9 with the code of this version, in English: the update from 0.17.0 with a made-up remote kept and the PIN still working, also at the second start; the reset with both questions, after which nothing was left; and a reset that was cut off, finished at the next start. Not tried: a phone with its own screen lock (you then confirm with that first), a running sleep timer, macros, and the other languages on the phone.

### Changed
- **"Forgot PIN?" erases everything BeamCtrl keeps on the phone:** every remote, your macros, the sleep timer and settings. Until now the files were deleted in the background, so an app closed at that moment could leave remotes behind without a lock. The page lists what goes and asks twice. The reset is written down first, and one that was cut off is finished at the next start.

## v0.17.0 (2026-12-22)

Checked on a spare test phone without an IR blaster before this release was published: sending codes to a real device was not part of this check.

### Added
- **The sleep timer survives a restart.** A waiting sleep timer is now set again by itself after the phone restarts or BeamCtrl is updated; you no longer have to open the app for that. BeamCtrl has a new permission for this (run at start-up) and uses it only while a timer is waiting: with no timer it never runs at start-up.
- **Tapping the tab you are already on goes back to the top** of Remotes and Add.

### Changed
- **Never a new unencrypted file.** If the phone's key storage gives no key, BeamCtrl no longer writes your remotes, macros or sleep timer unencrypted: it keeps them until the app closes and tells you so. A file from before encryption that is already there stays in use, and the app says that too.
- **Turning the phone keeps the page you were on** on wide screens.

### Security
- Releases are now signed with APK Signature Scheme v3 as well as v2, with the same key, so they install over earlier versions as before. Every build also checks the app's permissions against a fixed list, checks its libraries for known vulnerabilities and checks that the app writes nothing to the system log.

## v0.16.2 (2026-12-16)

Checked on phones with a debug build before this release was published: adding a TV remote from the code library, the remote screen (without sending anything), the remotes list, the warning on a phone without an IR blaster, Back, the app being closed by Android in the background, large text and display size, landscape, light theme and every language.

### Fixed
- **Back tapped twice quickly** (for example on Settings or the profile page) no longer closes the main screen too: it used to leave an empty screen with only the tab bar until you switched tabs.
- **Switch explanations in Settings are never cut short.** With larger text or a longer translation they ended in "…" after three lines; they now show in full.

### Changed
- **Large text and display size:** every tab in the tab bar keeps its full size, and the selected tab shows its name only when it fits whole (otherwise just its icon). Empty and error messages keep clear of the tab bar and scroll when they don't fit.
- **Landscape:** screens keep clear of side navigation buttons and the camera cutout on phones that have them at the side.

## v0.16.1 (2026-12-15)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **The floating tab bar sits lower.** It is now 12 dp above the navigation bar instead of 28 dp, so it sits closer to the bottom edge and covers less of the screen. Everything that floats above it (buttons and pop-up messages) and the room left at the end of lists move down with it, so the gaps stay the same.

### Documentation
- README: the Ctrl series table now lists DiagCtrl, the new offline phone test and report app. Docs only; the app itself is unchanged.
- README: the Ctrl series table now lists AuthCtrl, the new offline two-factor authenticator (TOTP, HOTP, Steam, Yandex and mOTP codes in an encrypted vault, with Aegis-compatible backups). Docs only; the app itself is unchanged.

## v0.16.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **A hidden easter egg.** Enter the Konami code (up, up, down, down, left, right, left, right) on the remote's D-pad and the screen turns into a disco. The buttons still send their IR codes as normal.

### Changed
- **System fonts only.** The app no longer bundles its own fonts: numbers, IDs and other fixed-width text now use your phone's built-in monospace font, and everything else uses the system font as before. The app is a little smaller too.

## v0.15.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **New look: Ctrl Tonal.** The background glows are gone. Every screen is built from deep, dark tones in one colour family (soft light ones in light mode), with cards as solid rounded blocks one tone above the background instead of glass.
- **Colours follow your wallpaper.** With "Colour from wallpaper" on (the default), the background, cards, text tones and accent all come from your wallpaper. Turn it off in Settings and the same tones are worked out from the app's own colour instead.
- **Buttons and the selected tab** use the accent: main buttons are filled with it, and the selected tab sits on a soft pill of a deeper accent tone instead of a white (or black) pill.
- **Stronger blur** on the floating tab bar: what scrolls under it is blurred more, and the bar is more see-through. "Reduce transparency" in Settings still makes it solid.
- **Switches** are one solid accent colour when on (no more two-colour gradient).

## v0.14.0 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **New look: Ctrl Island.** Cards and settings lists now sit in frosted-glass islands with rounded corners and a thin edge, over a true-black (or light) background with soft glows in two colours. Text inside cards keeps clear of the edges.
- **New app icon.** A drawn remote with an infrared light on a tile that follows your phone's theme: light in light mode, dark graphite in dark mode. With themed icons turned on, it takes your system colours like the other icons.
- **Reduce transparency** (Settings): turns the glass into solid panels and switches off the blur, if you find it easier to read or want to save a little battery.

### Changed
- **Colours from your wallpaper are now on by default.** The accent and the second glow colour come from your wallpaper (Material You). To keep the app's own sky blue, turn off "Colour from wallpaper" in Settings; if you had turned it off before, it stays off.
- **Switches** run from the accent into the second colour when on, the knob is white and springs across, and the phone gives a light tick when you flip one.
- **Tab bar**: the floating tab bar is frosted glass that blurs whatever scrolls under it, and the selected tab is a soft tint of the accent instead of a solid white (or black) pill.

## v0.13.2 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Text and icons are readable again.** The previous version made screen backgrounds see-through to show the glow, and on those screens text and icons without their own colour, such as screen titles, list names and top-bar icons, fell back to black on the dark background. They use the theme's text colour again.
- **No more bright blocks in lists.** Every row drew its glow past its own edges, so the rows stacked their glow on top of each other and the top of a list showed a bright, hard-edged block of colour. Each row now draws only its own part of the glow, so the glow looks the same as on the rest of the screen.
- **Labels above the big number are no longer cut off.** The first and last letters of the small labels at the top of the main card (for example the label on the left and the sort order on the right) were clipped by the card's rounded corners, left over from when the card had a box.

## v0.13.1 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The status bar is no longer black.** The app asked Android to paint the status bar (and the navigation bar) a solid colour, which your phone draws over the app. Both are now see-through, so the accent glow carries on behind the clock and icons, and the gesture bar sits over the app instead of a black strip.
- **The glow on every screen.** Screens, top bars, tab rows and the lock screen used to paint a plain background over the accent glow, so it only showed on some screens, or only behind the status bar. They now draw the same glow, lined up with the rest of the app, so it looks the same everywhere and nothing shows through when a list scrolls under a top bar.
- **A softer status bar over pictures.** The layer behind the clock is now slightly see-through (92%), so over a backdrop or artwork it reads as a soft shade rather than a solid band, while text that scrolls under it stays hidden.

## v0.13.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **The status bar follows the theme.** The strip behind the clock and icons now shows the app's soft accent glow over its background instead of plain black (or white), and lists scroll softly under it instead of stopping at a hard edge.

## v0.12.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Your phone's own font.** All text now uses your phone's system font (Roboto, or the font your phone maker uses) instead of the bundled Instrument Sans, so the app matches the rest of your phone. Numbers and code keep JetBrains Mono. The app is a little smaller because it no longer carries its own font.
- **A floating tab bar.** The tab bar at the bottom is now a rounded pill only as wide as its tabs, centred, slightly see-through with a soft shadow and no outline. The selected tab is a round white pill (black in light mode) with its name; the others show just their icon.
- **A smaller tab title.** Each tab's title is now 24-point semibold instead of the big bold heading, and sits right under "BeamCtrl", so lists start higher on the screen.
- **Icons in small tiles.** Icons in lists and settings sit in small rounded grey tiles, and grey icons are drawn in the text colour so they're easier to see.

## v0.11.1 (2026-12-02)

Built and checked by CI only: not yet run on a phone when it was published.

### Fixed

- **"Colour from wallpaper" now reaches every control.** With the switch on, standard controls such as loading spinners, text cursors and selections, sliders and date or time pickers also take your wallpaper's colour instead of staying in BeamCtrl's own colour.

## v0.11.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Colour from wallpaper.** A new switch in Settings, "Colour from wallpaper", lets BeamCtrl use your wallpaper's colour (Material You) as its accent instead of its own, for the glow, switches, highlights and anything else in the accent colour. It's off by default; black, white and the rest of the look stay the same.

### Changed

- **No more boxes.** Lists, settings groups, cards and stat tiles no longer sit in grey boxes: everything is straight on the background, separated by spacing and thin lines, like AdCtrl.
- **The big card at the top is no longer a coloured box.** Its big number and text now sit straight on the background in white (black in light mode), with the accent kept for highlights.
- **A simpler header.** The top of each tab shows "BeamCtrl" small and grey instead of the capitalised wordmark.
- **Main buttons are white pills** (black in light mode), like in the other Ctrl apps.

## v0.10.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A new look: Pulse.** BeamCtrl gets the calmer, more modern design that AdCtrl got first, replacing the violet "Signal" look. Dark mode is now pure black with deeper, borderless cards; light mode is a soft cool white. Dark or light still follows your phone.
- **A colour of its own.** BeamCtrl's accent is now sky blue instead of violet, so each Ctrl app is easy to tell apart while they all share the same look.
- **A soft glow.** A faint sky blue glow sits behind the top of the screen.
- **The selected tab is a white pill** (black in light mode) in the tab bar, instead of a violet one.
- **Main buttons are white pills** (black in light mode) instead of violet rounded rectangles.
- **Rounder controls.** Switches, chips, small buttons and the profile picture are now fully round.
- **A new font.** Text uses Instrument Sans instead of Space Grotesk, and small labels use it too instead of a monospaced font, so the app reads more calmly.
- **Cards no longer have outlines**; they stand out from the background by their colour alone.

## v0.9.2 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **A sleep timer survives an update or restart of BeamCtrl.** Android forgets alarms when the phone restarts, when BeamCtrl is force-stopped and when it's updated, but BeamCtrl kept the timer saved. So the timer silently never went off, while the sleep timer sheet kept showing "Sleep timer active … at 23:30", even after that time. Now BeamCtrl sets the alarm again every time it starts. A timer that is still ahead goes off at its time; one that was missed by up to 5 minutes goes off right away; one that is older than that is cleared, so the sheet no longer shows a stale time and your TV isn't switched off hours later. After a phone restart this happens when you open BeamCtrl (there is no start-up receiver, so no new permission). Needs a test on the phone: set a timer, update or force-stop BeamCtrl, open it again.

### Security

- **"Forgot PIN?" now asks for your phone's screen lock first.** Before, anyone holding your unlocked phone could tap "Forgot PIN?" on BeamCtrl's lock screen and, after one confirmation, delete every remote and turn the app lock off. Now BeamCtrl first asks for your phone's own PIN, pattern, password or fingerprint. If you cancel or it fails, nothing is deleted. The warning that every remote and setting will be deleted is still shown first. If your phone has no screen lock at all, the reset works as before.
- **Restoring a backup can only make privacy stricter.** "Restore from a file" took every setting from the file, so a backup file could turn "Hide in screenshots" and "Hide in recent apps" off, or make "Lock again" wait longer (up to "only when the app restarts"). Now a restore can turn those two switches on but never off, and can make "Lock again" shorter but never longer. Remotes, macros and the other settings restore as before.

### Project

- Unit tests (JUnit 4, test-only, not in the app) for the sleep timer start-up rule and the restore rule, run by CI on every build. `gradle/verification-metadata.xml` gains the checksums of JUnit 4.13.2 and Hamcrest 1.3, and the verification-metadata workflow now includes the test downloads.

## v0.9.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Footer badges translated.** The "Google-free · Telemetry-free · arm64" line at the bottom of the You page was still in English in Dutch, French and German; it now reads "Google-vrij · Zonder telemetrie", "Sans Google · Sans télémétrie" and "Google-frei · Ohne Telemetrie", like the other Ctrl apps.

## v0.9.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **BeamCtrl in French and German, following the phone's language.** With your phone set to French, BeamCtrl is now in French (formal "vous", as Android itself uses); set to German, it is in German (informal "du", as modern Android apps use). Every screen, message and the app lock are translated. Brand names, IR protocol names (NEC, RC5, RC6, Pronto…), file formats (Flipper Zero .ir, LIRC, irplus), the Flipper-IRDB library's own remote and button names, and units stay as they are, and like the Dutch version the brand line, badges, licence name and source link stay in English. Android's per-app language setting (Settings > Apps > BeamCtrl > Language) now offers English, Dutch, French and German, so you can also pick one for BeamCtrl alone.

## v0.8.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Macros.** A macro presses several buttons, on one or more remotes, with one tap: for example "Watch TV" turns the TV on, then the soundbar, then picks the TV's input. Make one with **New macro** on the Add tab (or the + next to Macros on the Remotes tab), then add steps: pick a remote and one of its buttons for each step, in order. Each step has a pause before the next one (none, 0.3, 0.5, 1, 2, 3, 5 or 10 seconds; tap a step to change it), and steps can be moved up or down or removed. Macros show at the top of the Remotes tab with a Run button (Stop while it runs). Steps whose remote or button you delete are removed from the macro. Macros are stored encrypted on the phone like your remotes (in their own file, `extras.json`), and they are included in **Back up to a file** and brought back by **Restore from a file**.
- **Volume keys control the open remote.** While a remote with Volume up/Volume down buttons is open, the phone's own volume keys press them (holding a key repeats, like holding the on-screen button, when Hold to repeat is on). Remotes without volume buttons, and every other screen, leave the volume keys to the phone. It's on by default and can be turned off in Settings (**Volume keys control the remote**). It doesn't work while you edit a remote or while a PIN screen is open.
- **Air-conditioner remotes remember their setting.** Air conditioners get their whole setting (mode, temperature, fan) with every press, so each code stands for one setting. On a remote whose device type is Air conditioner, the button editor has **This button sets**: a mode (off, cool, heat, dry, fan only, auto), a temperature (16 to 32 °C, optional) and a fan speed (optional). Buttons you haven't set are recognised from their names where possible (names such as "Off", "Cool_hi", "Heat_lo", "Dh" or "Cool 22", as in Flipper files). The remote then shows **Last setting sent** at the top, with the time, and remembers it between uses: BeamCtrl can't read the air conditioner, so this is what it last sent. Below it, − and + go one degree colder or warmer, and chips switch mode or fan speed, each by sending the remote's own button for that setting (they're greyed out when the remote has no such button). Nothing is sent that isn't one of your saved codes.
- **Rooms.** Put a remote in a room (Living room, Bedroom…) from its menu or by long-pressing it on the Remotes tab: pick a room you already have, **New room…**, or **No room**. As soon as there is a room, the Remotes tab shows a row of room chips (All and each room) to show only that room's remotes, and each remote's line shows its room.
- **Custom layouts.** **Layout** in a remote's menu chooses between the **Full remote** (as before) and **Buttons in a grid**: every button of the remote with 2, 3 or 4 per row, in your own order. Change the order with Edit buttons: open a button and tap **Move earlier** or **Move later**. Power keeps its accent colour in the grid.
- **Sleep timer.** **Sleep timer** in a remote's menu presses one of its buttons once (Power by default; pick any other) in 15, 30, 45, 60, 90 or 120 minutes, also with the screen off or BeamCtrl closed. The sheet shows the timer that's on, with **Cancel the sleep timer**. There is one sleep timer at a time, and restarting the phone cancels it. The timer goes off at the exact minute when you allow **Alarms and reminders** for BeamCtrl in Android's settings (the sheet has a shortcut); without it Android may run it up to 10 minutes late. This is the one new permission in this version: `SCHEDULE_EXACT_ALARM` ("Alarms and reminders"), which Android doesn't grant until you allow it. BeamCtrl still has no internet permission.
- **Four more named protocols: Panasonic, JVC, Denon and Sharp.** The button editor offers them next to NEC, Samsung, Sony and RC5/RC6, with an address and a command in hex like the others: Panasonic takes a 12-bit address and 8-bit command (the Kaseikyo frame with Panasonic's vendor id, as in Arduino-IRremote), JVC an 8-bit address and command, Denon and Sharp a 5-bit address and 8-bit command (sent with the inverted second frame those protocols use). Timings and bit layouts follow Arduino-IRremote's implementation. Exporting a remote with these codes to a Flipper Zero file writes them as raw timings, because Flipper's files have no matching named form.
- **BeamCtrl in Dutch.** With your phone set to Dutch, BeamCtrl is now in Dutch (written for Flanders, informal "je"): every screen, message and the app lock, including the code library's device categories. It follows the phone's language, so there's no language setting in the app; otherwise it stays in English. Brand names, protocol names (NEC, RC5, Pronto…) and units are not translated.
- **Backups now also hold macros, rooms, layouts and air-conditioner settings** (backup file version 3). Older backups still restore. A version 3 backup can't be restored by an older BeamCtrl: it says the file was made by a newer version instead of restoring half of it.
- **Import LIRC and irplus files.** "Import a file" on the Add tab (formerly "Import a Flipper .ir file") now also reads LIRC remote definitions (`lircd.conf`, as in the LIRC remotes database and WinLIRC) and irplus remotes (`.irplus`). From LIRC files it reads space- and pulse-encoded remotes (header, pre/post data, trailing pulse, constant-length gaps, `REVERSE`, `min_repeat`) and raw codes; RC5, RC6 and other bi-phase encodings are listed as skipped instead of guessed. From irplus files it reads Pronto hex, raw timings and the NEC format; other irplus formats are listed as skipped. The new remote takes the remote's name (and, for irplus, its brand) from the file, every code becomes a button, and well-known key names such as `KEY_POWER` or `KEY_VOLUMEUP` are put in their place on the remote. The file type is recognised from its contents, not its name.

### Project

- **Checksum list regenerated without the old entries.** `gradle/verification-metadata.xml` was regenerated on CI with the fixed workflow and committed exactly as printed (its SHA-256 matches the log). It now lists only the 375 components the build downloads today; the leftovers from earlier library and build-tool versions are gone.
- **The checksum list no longer collects old entries.** The hand-started workflow that regenerates `gradle/verification-metadata.xml` used to add the new checksums to the existing file, so entries for library versions that are no longer used stayed in it. It now clears the old entries first and writes only what the build uses, and prints the file's SHA-256 so the copy that gets committed can be checked against the log. Nothing in the app changes.
## v0.7.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It is the first release built with the new build tools (Android Gradle Plugin 9, stricter code shrinking), so update over your installed version and check that your data and settings are still there.

### Changed

- **Newer build tools and libraries; nothing changes in how BeamCtrl looks or works.** BeamCtrl is now built with the current stable toolchain: Android Gradle Plugin 8.11.1 → 9.5.1, Gradle 8.14.3 → 9.9.2, Kotlin 2.2.0 → 2.4.21 (with its Compose and serialization compiler plugins) and Compose BOM 2025.07.00 → 2026.09.00 (Compose 1.12.1, Material 3 1.4.0). The libraries move to the versions the newest Ctrl apps use: activity-compose 1.10.1 → 1.13.0, core-ktx 1.16.0 → 1.18.0, lifecycle (runtime-compose and process) 2.9.1 → 2.10.0, navigation-compose 2.9.1 → 2.9.8, datastore-preferences 1.1.7 → 1.3.0, kotlinx-serialization-json 1.9.0 → 1.13.0 and kotlinx-coroutines-android 1.10.2 → 1.11.0. No library was added, and the app is still Google-free and has no network permission (CI checks both).
- **Compiled against the Android 17 SDK.** Compose 1.12 needs `compileSdk` 37, so that goes from 36 to 37. The Android versions BeamCtrl runs on and targets are unchanged (`minSdk` 35, `targetSdk` 36), so Android treats the app exactly as before.
- **The app is shrunk by a newer R8.** Android Gradle Plugin 9 compiles Kotlin itself (the separate Kotlin Android plugin is gone from the build files) and brings the R8 version that understands Kotlin 2.4. BeamCtrl's own keep rules are unchanged.
- The checksums Gradle verifies every download against (`gradle/verification-metadata.xml`) were regenerated on CI for the new versions. Built and checked by CI only; not yet run on a phone.

### Project

Nothing in the app changed by these; they are about how BeamCtrl is built and signed on GitHub.

- **The signing key is no longer available to the build.** Until now the release key and its passwords were present in the same GitHub Actions job that runs Gradle, so any build plugin or library could in principle have read them. The build job now has no secrets at all and produces an unsigned APK. A separate job, which checks out no code and runs no Gradle, signs it with `apksigner`, and then refuses to hand it on unless it is signed by exactly the certificate published in SECURITY.md and README.md and its contents are identical to what the build job made. Releases are signed with the same key and the same signature scheme (v2) as before, so updates install as usual. The first release made this way will be the next version; until then this has only run on builds that publish nothing.
- **The build checks that the published fingerprint and the enforced one are the same.** If `build.yml`, SECURITY.md and README.md ever disagree about the signing certificate, the build fails.
- **Builds no longer use a saved Gradle cache.** BeamCtrl and other Ctrl apps had builds fail with "Dependency verification failed ... from repository Gradle Central Plugin Repository", and keep failing until the caches were deleted by hand. The cause (reproduced on DateCtrl): with a restored cache Gradle still fetches the plugin files from Maven Central on every build; when Maven Central can't be reached for a moment, Gradle takes the Kotlin plugin "marker" file from the Gradle plugin portal instead, the portal serves a different file under the same name, verification rightly refuses it, and the failed run then saved that state as the cache for every later run. Now every build and the weekly code scan start from a clean Gradle home, and the plugin portal is no longer a plugin source at all (`settings.gradle.kts`): everything the build needs is on Maven Central and Google's Maven. Dependency verification itself is unchanged and as strict as before.

## v0.7.0 (2026-11-20)

**This release encrypts some of what the app stores on the phone. An older version cannot read it afterwards, so export or back up anything you need before you update (details below).** Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Security

- **Your remotes are now encrypted on the phone.** Until now `remotes.json` (every remote you saved or built by hand: names, brands, buttons, layouts and their IR codes) was an ordinary file in BeamCtrl's private folder, protected by Android's own storage encryption and app sandbox only. It is now also encrypted with AES-256-GCM. The key is 32 random bytes kept in memory while the app runs and stored in `data.key`, itself encrypted by an AES-256-GCM key in the Android Keystore (the phone's secure hardware, StrongBox when the phone has it) that can't be copied off the phone. It needs no PIN or fingerprint and works the same with the app lock on or off. This protects the file when it is copied off the phone; it does not protect against something that can already read the running app's memory. Everything in the app works as before; nothing new to set up. **Make a backup (profile picture, Back up to a file) before installing this build**, as with any change to how data is stored.
- **What stays ordinary on purpose:** backup files and Flipper `.ir` exports (exactly the same formats as before, so they still restore and import anywhere), the settings (theme, haptics, hold to repeat and the other switches, which say nothing about your remotes), and the built-in code library (it ships inside the app and is the same for everyone). The app lock's PIN data was already protected by the phone's secure hardware and is unchanged.
- **How your existing remotes are moved over, without a moment where they could be lost:** at the first start, `remotes.json` is read as before. An encrypted copy is written to a temporary file and flushed to storage, read back from storage, decrypted and compared byte for byte with the original. Only if it matches does it take the place of `remotes.json`, in one atomic rename. There is no separate "delete the old file" step, so at every instant there is exactly one complete, readable `remotes.json`: the old one or the new one.
  - *If anything fails* (no working Keystore, storage full, a copy that doesn't compare equal, a rename that fails), the temporary file is removed and the original file stays in use exactly as it was. BeamCtrl then simply keeps working with the ordinary file and tries again at the next start.
  - *If the app is killed or the phone loses power halfway,* the file is either still the original or already the checked encrypted copy; the next start carries on. A leftover temporary file is overwritten.
  - *Both kinds are always readable:* an encrypted file starts with the marker `BEAMCTRL-REST1`; a file without it is read as an ordinary file.
- **If the key is ever gone** (it lives in this phone's secure hardware, so that could only happen if Android's Keystore loses it), BeamCtrl does not start empty and does not overwrite anything. It shows "Can't open your remotes" with **Try again**, and leaves every file untouched; nothing is saved while that screen shows. **Start empty** (after a confirmation) sets the unreadable `remotes.json` and `data.key` aside under the names `remotes.json.unreadable` and `data.key.unreadable` instead of deleting them, so you can restore a backup. "Forgot PIN?" on the lock screen still deletes the remotes, also ones that can't be opened.
- **Going back to an older build:** BeamCtrl 0.6.9 and older can't read the encrypted file; they set it aside as `remotes.json.unreadable` and show an empty list. If that happens, don't add anything: install this build (or a newer one) again and it puts the file back by itself, as long as no new `remotes.json` was written in between. Otherwise restore your backup. So back up to a file before going back to an older version.
- **An interrupted save is picked up again.** If the app died after writing a new `remotes.json.tmp` and before it replaced `remotes.json`, the complete temporary copy is now used at the next start instead of being ignored. Saves are also flushed to storage before they replace the old file. A damaged file that is set aside no longer replaces an earlier one that was set aside (the newer one gets the time in its name).

## v0.6.9 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A slightly lighter start.** BeamCtrl asked the phone's IR service whether there is an IR blaster, and which frequencies it supports, while the app was still starting. It now asks the first time the answer is needed: the blaster check when the first screen shows it, the frequency list when you open Settings. The answers are the same and are still asked only once.

### Project

- There were no home-screen widgets or Quick Settings tiles in BeamCtrl to remove (checked as part of the Ctrl series clean-up).

## Project updates (2026-11-19)

### Project

- **The weekly code scan no longer fails at random.** CodeQL has to watch the app being compiled, but its build could take the compiled code from Gradle's build cache instead, and then the scan stopped with "CodeQL detected code written in Java/Kotlin but this run didn't build any of it" (and GitHub mailed a failed run). The scan's build now runs with `--no-build-cache`, so the code is always compiled. No app changes, so no new version.

## v0.6.8 (2026-11-13)

A small privacy and security update. Your remotes and the code library work as before.

### Privacy

- **No Google code left in the app.** A tiny Google helper library (one Guava interface) that came in with Android's own libraries, and the start-up profile installer that needed it, are no longer built in. BeamCtrl now has no Google code at all, and the build checks for any library from Google, not only Play services and Firebase.
- **No debug logging in the app.** Release builds now strip debug, verbose and info log messages from the app and the libraries it uses.

### Security

- **Offline, guaranteed twice.** BeamCtrl never had the internet permission; the app now also removes it explicitly in case a library ever tries to add it, on top of the build check that refuses an APK with any network permission.
- **Checked build tools.** The build now checks the Gradle download against its published checksum, so a tampered build tool can't slip into a release.

## v0.6.7 (2026-11-12)

### Changed

- **Slightly smaller download.** The bundled JetBrains Mono font (numbers, readouts and labels) no longer carries the Cyrillic, Vietnamese and maths-alphabet letters BeamCtrl never shows itself, which takes about 0.1 MB off the download and 0.2 MB off the installed app. Everything looks the same; if a name or a log line shown in that font uses one of those scripts, those letters are now drawn with your phone's own font.

## v0.6.6 (2026-11-05)

BeamCtrl now needs Android 15 or newer.

### Changed

- **Needs Android 15 or newer.** Android 13 no longer gets security updates and Android 14's end early 2027, so BeamCtrl now supports Android 15, 16 and 17 only. On older phones the version you have keeps working, but it won't get updates.

## v0.6.5 (2026-11-05)

Confirmations are readable by accessibility apps again.

### Fixed

- "Can't be undone" confirmations (such as deleting a remote) can be read again by apps that use accessibility, such as password managers and automation apps. 0.6.4 hid them from those apps; now only the lock screen, the PIN screens and "Forgot PIN?" are hidden from them. Other apps' floating windows are still kept off these confirmations, and screen readers such as TalkBack keep working everywhere.

## v0.6.4 (2026-11-05)

More protection for the PIN screen and confirmations, and a way to check that a download really comes from this repo. BeamCtrl still has no internet permission, and nothing works differently in day-to-day use.

### Security

- **No floating windows over the PIN screen:** while the lock screen, a PIN screen, "Forgot PIN?" or a delete confirmation is open, other apps' floating windows (chat heads, overlays) are hidden, so they can't cover or imitate it. They come back as soon as it closes and keep working everywhere else in BeamCtrl. This uses Android's "hide overlay windows" permission, which is granted at install without a prompt. It isn't a network permission: BeamCtrl stays fully offline.
- **PIN screens hidden from accessibility misuse (Android 14+):** the lock screen and PIN screens are hidden from apps that use accessibility access to read the screen. Real accessibility tools such as TalkBack keep working.
- **Stricter about other apps' requests (Android 16+):** other apps can now only open BeamCtrl the way the launcher does.
- **Every library checked:** the build now refuses any library or build plugin whose SHA-256 doesn't match the one recorded in the repo.

### Project

- **Check a download:** this is the first release with GitHub build provenance. The release notes end with the APK's SHA-256, and `gh attestation verify BeamCtrl-v0.6.4.apk -R VoidedKN0X/BeamCtrl` proves the APK was built by this repo's workflow from the tagged commit. The README explains both, next to the signing-certificate fingerprint, and lists the new permission.

## Project updates (2026-11-05)

### Project

- **Proof of where each APK comes from:** from the next release on, the build workflow attests every APK with GitHub's build provenance (signed through Sigstore), and the release notes end with the APK's SHA-256. `gh attestation verify BeamCtrl-vX.Y.Z.apk -R VoidedKN0X/BeamCtrl` then proves an APK was built by this repo's workflow from the tagged commit.
- **Workflow audit:** a new zizmor workflow checks the GitHub Actions workflows for security problems whenever they change. zizmor itself is installed pinned to one version with its SHA-256.
- **Least privilege in CI:** every workflow now starts with no permissions, and each job asks only for what it needs. Only the release job can write, and it alone gets the permissions to sign the build provenance.
- **CodeQL:** a new workflow scans the app's code for security problems every week and when the app changes. Results go to the repo's Security tab; it never blocks a release.
- **Dependency verification:** a new workflow writes `gradle/verification-metadata.xml`, the SHA-256 of every library and Gradle plugin the build downloads, so the build can refuse anything that doesn't match. CLAUDE.md explains how to update it when a dependency changes.
- **Security check-up, no app changes:** the code was reviewed for privacy and security (permissions, the app lock, exported screens, backup files, logging). Nothing in the app needed fixing, so there's no new version.
- **Build checks:** every build now checks that the Gradle wrapper is an official Gradle release, that no Google Play services, Firebase, ML Kit, Play Core or Tink library ends up in the app, that the APK has no internet or network permission, and that it's signed with BeamCtrl's release key before it's published.
- **README:** the permissions section explains the one internal permission Android adds to every app, the Privacy section says BeamCtrl is Google-free and has no network destinations at all, and the Ctrl series list shows all 28 apps, with CallCtrl, ClockCtrl, ContactCtrl, DateCtrl, LijnCtrl, MailCtrl, RecorderCtrl and TextCtrl added.
- `.gitignore` now also keeps signing files (`*.p12`, `keystore.properties`, base64 keystores) and `google-services.json` out of the repo.

## Project updates (2026-11-03)

### Project

- **README:** the Ctrl series list now links to ChatCtrl, the Matrix chat app in the series. No app changes, so no new version.
- **README:** the Ctrl series list now includes SumCtrl, the offline calculator, unit converter and work-tools app. No app changes, so no new version.

## Project updates (2026-11-02)

No new app version: these changes are to the repo only, and the app is the same as 0.6.3.

### Project

- **New SECURITY.md** explains how to report a security problem privately (through the repo's Security tab, not a public issue), what counts as a security problem for an offline app like BeamCtrl, and how releases are protected, with the release key's SHA-256 fingerprint.
- **New issue forms** for bug reports and feature requests. The bug form asks for the BeamCtrl version (shown at the bottom of the You page), the Android version and phone, the device you're controlling and where you installed BeamCtrl from. Blank issues are off, and there's a link for reporting security problems privately.
- **README: new "Is it safe to install?" section**: the code is open source, every release is built by GitHub Actions from this repo and signed with the same key (with its fingerprint to check with AppVerifier), and a table of BeamCtrl's two permissions (IR blaster and fingerprint unlock), with no internet permission.
- **README: clearer install steps** for people new to GitHub: on the Releases page, scroll to **Assets** and tap the file ending in `.apk`; the "Source code" files aren't the app.
- **README: new "How BeamCtrl is made" section**, saying it's a one-person project written with the help of AI.
- **README: other updates**: the empty Screenshots section is gone, the Requirements now mention the fingerprint permission for the optional app lock, the Support section points to the issue forms and SECURITY.md, the Ctrl series table lists every current app (RideCtrl, SynapseCtrl and WrtCtrl added), and the License section says BeamCtrl isn't affiliated with any TV maker.

## v0.6.3 (2026-11-02)

### Fixed

- **Bottom sheets no longer show a stray grey box or outline.** The thin border around bottom sheets was drawn in the wrong place: a grey rectangle could sit partway down an open sheet, cutting across its first rows, and a stray rounded outline could show near the top of the screen. Bottom sheets are now a plain surface (dark grey in dark mode, white in light mode) with rounded top corners and no outline; the dimmed background already sets them apart. This fixes every bottom sheet in BeamCtrl: the long-press menu on a remote (Edit buttons, Rename, Delete), the button editor, **Place on remote**, **Device type**, and the **Lock again** choice in Settings.
- Dialogs keep their thin border, and popup menus keep the look from 0.6.2. Nothing else changes.

## v0.6.2 (2026-11-02)

### Fixed

- **Popup menus no longer show a grey box**: the ⋮ menu on a remote (Rename, Device type, Export as Flipper file, Delete remote) used Material's default shadow, which the phone drew as a grey, square-ish edge around the menu, most visible in light mode. It's now a flat Signal surface (dark grey in dark mode, white in light mode) with 16dp rounded corners, a thin card border and no shadow, matching the cards and sheets elsewhere in BeamCtrl.
- **Menu items follow the Signal colours** in both modes: names in the normal text colour, icons in the muted grey, and **Delete remote** (name and icon) in the error red. Nothing else about the menu changes: same items, same order, same actions.

## v0.6.1 (2026-10-25)

A clean-up and hardening release: no new features and no changes to how BeamCtrl looks.

### Fixed

- **A held button can no longer keep sending after you leave the app.** If you were holding a volume, channel or arrow key (with **Hold to repeat** on) and pressed Home, switched apps, swiped BeamCtrl away or the screen turned off, the phone could keep repeating that code in the background for up to 15 seconds. Holding stops the moment BeamCtrl leaves the screen.
- **Importing a very large or broken Flipper .ir file no longer risks closing the app.** BeamCtrl now reads a file signal by signal and ignores lines it doesn't use, instead of first loading every line of the file into memory, so a huge file (or one with millions of numbers on a line) is handled calmly: the usable signals are imported and the rest are reported as skipped, as before.
- **A Pronto code with an oversized word** (more than four hex digits, such as `FFFFFFFF`) is now refused with "not a Pronto code" in the button editor, an import or a backup, instead of producing a broken signal.
- **No crash when the app lock locks as BeamCtrl closes.** With **Lock again** set to as soon as you leave, pressing Back on the first screen or swiping BeamCtrl away could make the lock screen (and its fingerprint prompt) try to open on a window that was already closing. BeamCtrl still locks straight away and opens on the lock screen next time, but no longer tries to show it while closing.
- **A full or failing phone storage no longer closes BeamCtrl.** If saving your remotes or a setting fails, the app keeps working with what's on screen and tries again on your next change; the last saved copy stays as it was. If the settings file can't be read, BeamCtrl starts with the default settings instead of closing.

### Security

- **One less way into the app from outside.** A background receiver that an Android library adds to every app (for app-store and developer tools) is removed, so BeamCtrl's launcher screen is the only part of it other apps can start. BeamCtrl still has **no internet permission** and works fully offline.

### Changed

- Internal cleanup: removed unused texts left over from the old Theme and wallpaper-colour settings and the old Support row.

## v0.6.0 (2026-10-25)

### New

- **Light mode that follows the device theme.** BeamCtrl now switches between dark and light by itself, following your phone's **Dark theme** setting (Settings › Display on most phones). There is still no theme setting in the app, and wallpaper colours (Material You) stay off. Switching the phone's theme, or a dark theme schedule kicking in, changes BeamCtrl straight away, without restarting it.
- **Signal Light**, the light version of the Ctrl / Signal look: a warm off-white background (#F5F5F1), white cards and sheets with a thin light-grey border (#DEDED7), near-black text (#0B0B0D) and grey secondary text (#5C5C64). Every screen has it: the Remotes tab, every remote, the code library, Add, brand finder, Turn off any TV, the button editor, the You page, Settings, the app lock and PIN screens, and every dialog, menu and bottom sheet.

### Changed

- **Remote keys in light mode** are white (#FFFFFF) with a thin light-grey edge (#DEDED7), like the lock screen keypad; the **power key** and the **OK key** in the middle of the d-pad stay violet-filled with dark symbols, in both modes. The d-pad disc and the volume and channel rockers are white with the same edge.
- **The violet accent stays the same fill in both modes** (#B48CFF with dark content) for hero cards, main buttons, the power and OK keys, the selected tab, switches that are on and filled PIN digits. For accent **text, icons and thin lines** on the light background (the slash in BEAM/CTRL, READY status, text buttons such as Cancel and OK, the selected item in pick lists, the outlined fingerprint key, focused text fields, the Add button tile, the signal light in a remote's top bar, the power icons in the code library, the step counter in Find your TV's brand, loading spinners), light mode uses a deeper violet (#6A3BDB) so it stays easy to read. Dark mode is unchanged.
- **Status and navigation bars** follow the theme too: the same colour as the background, with light icons in dark mode and dark icons in light mode. The window colour while BeamCtrl starts up follows the phone's theme as well, so there's no dark flash when opening it in light mode.
- **Switches in light mode**: grey track (#DCDCD5) with a grey knob when off, violet track with a dark knob when on.
- **Bottom bar in light mode**: white at 92% with a thin grey border (#D2D2CA); the selected tab is still a violet block.
- **App lock in light mode**: white keypad keys with a thin edge, empty PIN cells with a grey edge (#C9C9C1), and errors such as "Wrong PIN" in a deeper red (#D93636) that reads well on light.
- **Progress bar** in Turn off any TV keeps the violet fill on a light grey track (#E2E2DC) in light mode.
- The quick **power key on the last-used remote card** stays a dark key with a violet symbol in both modes, since it sits on the violet card.

## v0.5.0 (2026-10-25)

BeamCtrl gets **Ctrl / Signal**, the new look shared by every Ctrl app: near-black, high contrast, one violet accent and a sharper, squarer shape language. Every feature, screen and setting works exactly as before; only the look changes.

### Changed

- **New colours everywhere**: a near-black background (#08080A), dark grey cards with a thin border, light text, and a single violet accent (#B48CFF) for the things that matter: power keys, OK, the selected tab, switches that are on, and main buttons. The old ember (orange) accent and the red power keys are gone; power is now always the accent.
- **New fonts**: Space Grotesk for all text and headings, and JetBrains Mono for numbers, codes, counts, section labels and the keypad digits. Both are built into the app (SIL Open Font License 1.1), so nothing is downloaded. They replace Manrope.
- **Status and navigation bars** now always match the app's background, with light icons, edge to edge.
- **Top bar**: the main tabs show a **BEAM/CTRL** wordmark at the top left (the slash in the accent) and your profile picture at the top right as a rounded square. A small accent square on the profile picture shows the IR blaster is ready. Tapping it still opens the You page with Settings, Backup and About. The tab's name sits underneath in large type.
- **Pushed screens** (a remote, the code library, Settings and so on) have a square back button and the title next to it, instead of a plain arrow; actions such as Edit and the ⋮ menu are square buttons too. **Done** while editing a remote is a small accent button.
- **Remotes tab**: the remote you used last is a big accent card at the top with its name, type, button count and its own power key, so you can switch it on without opening it. The rest are listed underneath as plain rows with a thin line between them, the device type icon, brand and button count, and a quick power key. Long-press still opens Edit, Rename and Delete, on both the card and the rows.
- **Remote keys** look like the keys on the lock screen: dark grey rounded-square keys with a thin border, instead of round ones. The **power key is accent-filled**, the **d-pad** is a dark grey disc with a thin border and an **accent OK key** in the middle, volume and channel are tall rounded rockers, and key names under the keys are short mono capitals. The **number pad** uses the same keys as the lock screen keypad, with JetBrains Mono digits. A pressed key lights up towards the accent, and its edge turns accent. In edit mode keys still get an accent outline, and **Add button** is an outlined accent tile.
- **Bottom bar**: a floating dark bar 20dp from the sides, with a thin border and squarer corners. The selected tab is an accent block with its icon and name; the other tab shows just its icon. It replaces the frosted-glass tab bar (the blur library it used is no longer in the app).
- **Switches** are the new Ctrl switch: a rounded rectangle with a square knob, accent when on and grey when off. The whole row still toggles, and screen readers still announce it as a switch.
- **Settings and You page**: section names are small spaced-out mono capitals (BACKUP, PRIVACY AND SECURITY, ABOUT…), groups are dark cards with thin lines between rows, and icons are outlined. The IR blaster row shows a mono **READY** or **MISSING** status with a status square.
- **You page**: a close button with a mono PROFILE label at the top, then a 68dp accent square with a phone icon next to this phone's name, and the remote count and blaster status in mono underneath. Settings sits under **APP**. **Support BeamCtrl** is now a big accent button at the bottom of the page (it was a row in About), followed by the line "GOOGLE-FREE · TELEMETRY-FREE · ARM64" and the version.
- **App lock and PIN screens**: a 72dp accent square with the lock, "VKNXWORKS · CTRL" in mono, then **Locked** in large type (was "BeamCtrl is locked"). PIN digits are small squares, filled in the accent as you type. The keypad is three columns of tall rounded-square keys with JetBrains Mono digits. The **fingerprint** is now a key on the keypad (bottom left, outlined in the accent) instead of a "Use fingerprint" button underneath; when a PIN needs confirming, that spot becomes the accent OK / Next / Done key. Delete is an icon-only key on the right. How the lock works is unchanged: same PIN rules, same fingerprint unlock, same "Forgot PIN?".
- **Code library**: the search field is a dark field with a thin border that turns accent while you type. Categories, brands and remotes are plain rows with thin lines between them and mono details; remotes with a power code show an accent power icon.
- **Find your TV's brand** and **Turn off any TV**: the big power key is an accent rounded square instead of a red circle; while Turn off any TV is sending, it becomes a dark Stop key with an accent edge. The progress bar is thin and accent, counts and code numbers are in mono, and the last-sent codes are a card with thin lines between them.
- **Brand pages**: the test keys follow the remote style (accent power, dark grey volume and mute keys).
- **Button editor**: the protocol picker uses squarer chips (accent when selected) with mono names, text fields are dark with an accent edge when focused, and Test is a dark secondary button next to the accent Save.
- **Dialogs, menus and bottom sheets** are dark grey with a thin border and larger rounded corners.
- **Empty and error messages** show their icon in a dark rounded square instead of a circle.
- Brand rows on the Add tab show the protocol on the right in mono.

### Removed

- **Theme** and **Use wallpaper colours** in Settings › Appearance (and with them the whole Appearance group). BeamCtrl is now dark only, like every Ctrl app. A theme or wallpaper-colour choice saved earlier, or in a backup file, is kept in the file but no longer changes anything.

## v0.4.4 (2026-10-21)

### Fixed

- **Unlock with fingerprint now really works.** BeamCtrl was missing the Android permission that lets an app use the fingerprint sensor, so the phone always answered "no fingerprint available": **Unlock with fingerprint** under **Settings > Privacy and security** stayed greyed out with "Set up a fingerprint on this phone first", even with a fingerprint set up, and the lock screen only ever asked for the PIN. The permission is now included, so you can turn on fingerprint unlock after updating. It still only accepts strong biometrics such as the fingerprint sensor, and BeamCtrl never sees your fingerprint itself; Android only tells it whether the match succeeded.

## v0.4.3 (2026-10-21)

### Fixed

- **Fingerprint unlock works again after you leave the app**: once you'd left BeamCtrl with the back gesture or by swiping home, the lock screen no longer asked for your fingerprint when you came back, and tapping **Use fingerprint** did nothing either; only the PIN worked until the app was force-closed. The fingerprint prompt was asked for while BeamCtrl was still coming back on screen, and the phone dropped it without answering, which left BeamCtrl waiting for an answer that never came. Now the prompt only opens once BeamCtrl is fully back on screen, a prompt that never answered can't block the next one, and the lock screen offers your fingerprint again every time you come back to it, not just the first time after it locked.

## v0.4.2 (2026-10-21)

### Privacy

- **No hidden dependency list in the APK**: Android's build tools used to tuck an encrypted list of the app's libraries, readable only by Google, into the APK's signature block. It's no longer added, so the APK holds nothing that only Google can read and passes F-Droid's check for it. Nothing changes in the app itself.

## v0.4.1 (2026-10-21)

### Changed

- **Use wallpaper colours** is the new name of the Dynamic colour switch in Settings › Appearance, with "Replaces the default colours with ones from your wallpaper" underneath, the same wording as in every Ctrl app
- All text is now in one place, ready for translations: every screen, button, message and error (about 250 texts), including key names such as "Volume up", device types, the code library's categories and the code editor's checks. Nothing changes in English
- Screen readers now call the profile picture "You", like in the other Ctrl apps (before: "You and settings")

### Fixed

- **Counts read correctly for one item**: "1 button", "1 remote" and "1 code ready" instead of "1 buttons", "1 remotes" and "1 codes ready" (in the code library, the remote cards, importing a Flipper file and Turn off any TV)
- A failed fingerprint prompt could show a technical error message instead of "Couldn't unlock with your fingerprint"

## v0.4.0 (2026-10-21)

Settings now open from your profile picture, like in every Ctrl app, and backing up to a file is now the way to move BeamCtrl to another phone.

### New

- **Your profile picture at the top right** of the Remotes and Add tabs opens the new **You** page. BeamCtrl has no accounts, so it shows the same round placeholder picture as the other Ctrl apps. The You page has a card for this phone (its name, how many remotes you have and whether the IR blaster is ready), then **Backup**, **Settings** and **About** with the version underneath
- **Back up to a file** (tap your profile picture › Backup): saves **everything** in one file, using Android's file picker so you choose the name and the folder (Downloads, an SD card, a USB stick or any cloud storage app you have installed). The file holds every remote with all its buttons and codes, and every setting: theme, dynamic colour, vibrate on press, hold to repeat, number pad, keep screen on, lock again, hide in screenshots and hide in recent apps. It never holds the app lock's PIN or fingerprint keys (they belong to this phone's secure hardware), or whether the app lock is on. Works even before you've added a remote
- **Restore from a file** (same place): pick a backup file, check what's in it, then confirm. The confirmation says when the backup was made, how many remotes it has and how many are on the phone now, and that restoring **replaces** every remote and setting on this phone. The app lock and its PIN stay exactly as they are on this phone. Works on another phone, so this is how you move your remotes to a new phone: back up on the old one, copy the file over, restore on the new one, then set up the app lock there if you want it
- **Restoring checks the whole file first and refuses anything malformed**, instead of skipping or repairing parts of it: a file that isn't a BeamCtrl backup, one that's damaged or was edited by hand (unknown or missing fields, wrong values, duplicate remotes or buttons, names that are too long, codes the IR blaster can't send, more than 500 remotes or 500 buttons on a remote), one bigger than 4 MB, or one made by a newer BeamCtrl. You see why in a message, and nothing on the phone changes. A restore either brings back exactly what was backed up or changes nothing

### Changed

- **Settings moved to your profile picture**: there's no **Settings** tab any more, so the bottom bar only has **Remotes** and **Add**. Tap your profile picture at the top right, then **Settings** for Appearance, Privacy and security (app lock, hide in screenshots, hide in recent apps), IR blaster and Buttons. **Backup** and **About** (Support BeamCtrl, Report a bug, Source code, Licence) are on the You page itself
- **"Export all remotes" is now "Back up to a file"** and also saves your settings. **"Restore from backup" is now "Restore from a file"** and replaces what's on the phone after asking first, instead of adding the file's remotes to the ones already there. Files exported by earlier versions still restore: they replace your remotes and leave your settings as they are
- **No more phone-to-phone transfer through Android.** BeamCtrl was already left out of cloud backups; now it's also left out of Android's own phone-to-phone transfer (for example when setting up a new phone from the old one with a cable or over Wi-Fi), so nothing from BeamCtrl leaves the phone unless you back it up to a file yourself. Use **Back up to a file** and **Restore from a file** to move your remotes
- **Forgot PIN?** on the lock screen now says you can restore everything from a backup file afterwards (tap your profile picture › Restore from a file)
- **README**: Getting started, the App lock section and Support now say "tap your profile picture › Settings"; new Backup and moving to a new phone section; Privacy explains that BeamCtrl isn't in Android's cloud backup or phone-to-phone transfer

## v0.3.1 (2026-10-21)

### Changed

- **Hide in screenshots** and **Hide in recent apps** are now two separate switches in Settings > Privacy and security, both off by default, the same in every Ctrl app. **Hide in screenshots** keeps BeamCtrl out of screenshots and screen recordings (and blanks its preview in recent apps); **Hide in recent apps** only shows a blank card in the recent apps view, so screenshots still work. If you turned on the single switch in 0.3.0, both new switches start on
- The lock screen and the PIN screens are always kept out of screenshots, and with the app lock on the recent apps view always shows a blank card, whatever the switches say
- **README**: the App lock section uses the same wording as the other Ctrl apps and describes the two switches

## v0.3.0 (2026-10-21)

The app lock: the same one as in every other Ctrl app, with its own PIN and optional fingerprint unlock, so nobody else can use or change your remotes.

### New

- **App lock** (**Settings > Privacy and security > App lock**, off until you turn it on). BeamCtrl asks for its own app PIN when you open it. The PIN needs at least 6 digits and is separate from your phone's; very obvious ones like 111111 or 123456 are refused. You choose it twice when turning the lock on
- **Unlock with fingerprint** (optional): only strong biometrics such as your fingerprint, not face unlock that only uses the camera, which a photo can sometimes fool. The PIN is still needed after the phone restarts and at least every 72 hours, the same as Android does for your screen lock
- **Lock again**: as soon as you leave the app (the default), after 1, 5 or 15 minutes or 1 hour away, or only when the app restarts. Exporting or restoring a backup file and opening a link in your browser don't count as leaving, unless you stay away longer than 5 minutes
- **Change app PIN** asks for your current PIN first, and turning the app lock off asks for the PIN too
- **Forgot PIN?** on the lock screen deletes every remote and setting on the phone and turns the lock off, because the PIN can't be recovered. If you exported your remotes to a file, you can restore them afterwards
- **Hide in screenshots and recent apps** (Settings > Privacy and security, off by default): keeps BeamCtrl out of screenshots, screen recordings and the recent apps view. The lock and PIN screens are always hidden, and with the app lock on the recent apps view always shows a blank card

### Changed

- **Settings are in the same order as in the other Ctrl apps**: Appearance first, then Privacy and security, then IR blaster, Buttons, Backup and About
- **"Wallpaper colours" is now "Dynamic colour"** ("Use colours from your wallpaper instead of ember"), like in the other Ctrl apps
- **No cloud backup any more.** Your remotes and settings are no longer put in Android's cloud backup, so nothing from BeamCtrl goes to a backup service. They still move to a new phone in a direct phone-to-phone transfer, and **Export all remotes** still saves them to a file you keep. The app lock isn't transferred: its keys belong to this phone's secure hardware, so you set it up again on the new phone
- **README**: new App lock section, backups explained under Privacy, and AdCtrl and MemoCtrl added to the Ctrl series table

### Security

- **The PIN can't be guessed off the phone.** It's never stored. It's stretched with 600,000 rounds of PBKDF2 and mixed with a secret held in the phone's secure hardware (StrongBox where available), so copying BeamCtrl's files to a computer isn't enough to try PINs there
- **Wrong PINs lock the screen**: after 5 tries you wait 30 seconds, doubling with every further 5 wrong tries up to 15 minutes. Restarting the app or the phone, or changing the clock, doesn't reset the wait
- **Fingerprint unlock can't be faked**: the fingerprint has to unlock a key in the phone's secure hardware, so a tampered "success" on a rooted phone doesn't open the app. Adding a new fingerprint turns fingerprint unlock off until you turn it on again with your PIN

## v0.2.9 (2026-10-20)

### Changed

- **64-bit ARM phones only.** BeamCtrl now ships only the 64-bit ARM (arm64-v8a) build that nearly every phone from the last several years uses, like every Ctrl app, so the download is smaller. Old 32-bit phones and x86 devices (emulators, some Chromebooks) are no longer supported.
- **README**: Requirements say 64-bit ARM phones only

## v0.2.8 (2026-10-20)

BeamCtrl is now Google-free and de-Googled. Nothing changes in how you use it.

### Privacy

- **No mention of Google left in the app's own code.** BeamCtrl has no Google Play services, Firebase or other Google services and never contacts Google (it has no internet permission at all). The last mention of Google inside the app, a technical note in its setup file, is gone. It works the same on de-Googled phones such as GrapheneOS, CalyxOS, /e/OS and LineageOS without Google apps.

### Changed

- **README**: the Google-free line now reads "Google-free and de-Googled": no Google Play services, Firebase or other Google services, the app never contacts Google, and it works the same on de-Googled phones (GrapheneOS, CalyxOS, /e/OS, LineageOS without Google apps). It's the only place Google is mentioned in the README.

## v0.2.7 (2026-10-20)

### Privacy

- **No more usage stats: BeamCtrl is now telemetry-free.** The optional anonymous usage stats are gone completely, along with the Usage stats setting and the one-time question. The app no longer contacts VKNXWorks' stats server at all, and the settings it used are deleted from your phone when you update
- **No internet permission any more.** The stats were the only thing that used it, so BeamCtrl no longer asks for it and can never connect to the internet. Remotes, the code library, Turn off any TV, imports and backups always worked offline and still do

### Changed

- **README**: a Screenshots section (screenshots are coming soon), and a link preview image (`.github/assets/social-preview.png`) with BeamCtrl's icon, name and summary, for when the repo is shared on Reddit, Discord or elsewhere. It also gets a "Telemetry-free" badge and tag, and a Privacy section in place of the old Usage stats section, and the permissions list now says the IR blaster only

## v0.2.6 (2026-10-19)

### Changed

- **One About section in every Ctrl app**: Support, Report a bug, Source code and Licence (GPL-3.0), with the version underneath, at the bottom of Settings. The rows are in the same order, with the same wording and icons, as in the other Ctrl apps. The new **Report a bug** row ("Found a problem or have an idea? Open an issue on GitHub") opens BeamCtrl's issue tracker, and the old "Source code and issues" row is now simply **Source code**

## v0.2.5 (2026-10-19)

### New

- **Support BeamCtrl** under Settings → About opens VKNXWorks' GitHub Sponsors page in your browser. BeamCtrl is free and open source, and this is the place to sponsor its development if you'd like to.
- **New About group at the bottom of Settings.** Besides **Support BeamCtrl** it has **Source code and issues**, which opens BeamCtrl's GitHub page where you can read the code and report bugs, and **Licence**, which opens the GNU General Public License v3.0 that BeamCtrl is released under. The app version line stays underneath.
- The README's **Support the project** section now also points to the **Support BeamCtrl** button.

## v0.2.4 (2026-10-19)

BeamCtrl is now completely Google-free. Nothing changes in how you use it.

### Privacy

- **Emoji no longer make BeamCtrl ask Google for a font.** A standard Android library inside the app asked Google Play services for a downloadable emoji font every time BeamCtrl started, which could make Google Play services fetch that font from Google. This lookup is now switched off: emoji are drawn with your phone's own emoji font. On phones without Google Play services nothing changes; on other phones, emoji can look slightly different if the phone's built-in emoji font is older.
- **Checked: BeamCtrl is Google-free.** It contains no Google Play services, Firebase, ML Kit, Google Cast or Play Core, and it doesn't load fonts or anything else from Google's servers.

### Changed

- **README: new Google-free line** under Requirements: works without Google Play services, contains no Google libraries that contact Google, and draws emoji with your phone's own emoji font.
- **README brought up to date with BeamCtrl 0.2.3.** The install steps no longer say your "login" is kept on update (BeamCtrl has no account); they now say your remotes and settings are kept. The feature list now also mentions the Vibrate on press, Keep screen on and Number pad settings, and that the colours are either BeamCtrl's ember accent or your wallpaper's Material You colours. Requirements now list the permissions the app asks for: the IR blaster, and internet only for the optional usage stats. No change to the app itself

## v0.2.3 (2026-10-19)

A privacy review of the new optional usage stats. They're still off unless you said yes, and the review confirmed that they're the only thing in BeamCtrl that uses the internet: remotes, the code library, Turn off any TV, imports and backups never go online, and the stats only ever go to the stats server over HTTPS, without redirects, cookies or caching. This release makes switching them off take effect even more strictly.

### Security

- **Switching usage stats off now throws away anything not yet sent.** Before, a stat recorded just before you switched them off could still be waiting in the app, and if you switched stats back on within a few seconds it could have been sent after all. Now everything waiting is discarded the moment you switch stats off, so nothing recorded before that point can ever go out

### Changed

- **README: the usage stats list is now exact.** It now also mentions that saving a remote from the code library is counted (with its device type), and that Turn off any TV records whether it carried on from where it stopped. Nothing new is collected; these were already listed in the 0.2.2 notes
- **All Ctrl apps in the README.** The README's Ctrl series table now lists all 14 apps. New in the table: [ArrCtrl](https://github.com/VoidedKN0X/ArrCtrl) (Radarr, Sonarr, Prowlarr, Bazarr, qBittorrent, autobrr and Cleanuparr in one app), [PaperCtrl](https://github.com/VoidedKN0X/PaperCtrl) (scan and browse documents on Paperless-ngx), [ProxCtrl](https://github.com/VoidedKN0X/ProxCtrl) (manage your Proxmox VE server) and [TrueCtrl](https://github.com/VoidedKN0X/TrueCtrl) (monitor and manage your TrueNAS server). Every app in the table is also in the [CtrlF-Droid repo](https://voidedkn0x.github.io/CtrlF-Droid/) for automatic updates. No change to the app itself.

## v0.2.2 (2026-10-19)

**BeamCtrl now has the internet permission, used only for optional anonymous usage stats.** Until now BeamCtrl had no internet access at all. It still works fully offline: your remotes, the code library, Turn off any TV, imports and backups never go online. The new permission is used for one thing only, the usage stats below, and they're **off unless you say yes**. If you say no (or never answer), BeamCtrl sends nothing.

### New

- **Optional anonymous usage stats.** When you first open this version, BeamCtrl asks once whether you'd like to share anonymous usage stats, so I can see how many people use the app and which features they use. Nothing is sent unless you tap **Share stats**, and you can switch it on or off any time in **Settings > Usage stats**
- **What's shared:** which screens you open (for example "Remotes", "Library" or "Settings", never which remote), the kind of device a remote is for (TV, air conditioner, projector and so on) the first time you press one of its buttons on each visit, that you searched or browsed the code library and which device type you picked, that you saved a remote from the library, that you started Turn off any TV, whether your phone has an IR blaster, the app version, Android version, phone model, language, and phone or tablet
- **What's never shared:** your remotes' names, brands, models or IR codes, what you search for, files you import or back up, or any ID that follows you between sessions. Each session gets a new random ID, and stats from before and after you switch them off and on again aren't linked
- **Where it goes:** to VKNXWorks' own self-hosted server (Aptabase), not to Google or any analytics company. Builds you make from source can't send stats at all, and the setting doesn't appear in them

### Changed

- **Internet permission added, for the usage stats only.** Earlier versions removed the internet permission entirely. This version asks for it so the optional stats can be sent; the network-state permission is still removed, and the IR blaster permission is unchanged
- **PrintCtrl in the Ctrl series list.** The README's table of Ctrl apps now includes [PrintCtrl](https://github.com/VoidedKN0X/PrintCtrl), the app for Bambu Lab printers through a self-hosted Bambuddy server, and Spoolman spools.
- The README has a new **Usage stats** section listing exactly what's collected, and explains that the app still works fully offline

## v0.2.1 (2026-10-18)

A security check of the new code library and Turn off any TV. Everything works as before, with one change to when Turn off any TV stops.

### Security

- **Turn off any TV now stops when you leave the app.** Before, going to the home screen, switching to another app or locking the phone while it was running kept the IR blaster sending power codes in the background for up to about a minute and a half, with no way to tap Stop. It now stops straight away in all of those cases, just as it already did when you went back from the screen. When you come back, tap Continue to carry on from where it stopped.
- **A damaged entry in the code library can't close the app.** If a remote's entry in the built-in library is ever unreadable, it's left out of the list instead of stopping the whole library from opening, and the library screens show nothing rather than closing the app if the library can't be read.

### Checked, no change needed

- BeamCtrl still has no internet access: the released app asks only for the IR blaster permission, and the code library is read from inside the app.
- Remotes from the library, files you import and backups you restore all go through the same checks (size, number of buttons, carrier frequency, signal length and names).
- Turn off any TV can only be started from its own screen, never from outside the app, and always ends after the 368 codes in the list.

## v0.2.0 (2026-10-18)

A built-in code library with thousands of remotes, and a way to turn off any TV.

### New

- **Code library with 8,581 remotes.** Open **Add → Search all remotes** to find a remote by brand or model, or browse by device type: TVs, soundbars, AV receivers, projectors, streaming boxes, cable boxes, air conditioners, fans, lights and about 40 more. The remotes come from the [Flipper-IRDB](https://github.com/Lucaslhm/Flipper-IRDB) community database.
- **Try before you save.** Each remote in the library opens as the finished remote, with the same layout you'll get after saving, and every button already works. Point your phone at the device, try a few buttons, then give it a name and save it.
- **Picking a brand with only one remote opens it straight away**, and brands with several list every model with how many buttons it has. A small power icon marks remotes that have a power button.
- **Turn off any TV.** Open **Add → Turn off any TV** and tap Start. BeamCtrl sends the power code of every TV in the library, 368 in all, with the most common TVs first. A full run takes about a minute; tap Stop as soon as the TV switches off.
- **Find the code that worked.** After stopping, the last eight codes sent are listed with a Test button each, so you can find which one switched your TV off. The search button next to each opens that brand's remotes in the library.
- The screen stays on while codes are being sent, and sending stops when you leave the screen.

### Changed

- **Still fully offline.** The library is built into the app (about 5 MB), so BeamCtrl still has no internet access. New remotes from the database arrive with app updates.
- Remotes from the library go through the same checks as imported Flipper files. Buttons that use a code format BeamCtrl can't send yet (for example Panasonic's Kaseikyo) are left out, and the remote says how many.
- **Vizio** remotes now have the d-pad, OK, back, home, menu, exit, info and playback buttons as well as power, volume, channels, input and numbers.

### Fixed

- **Philips:** channel up and down sent the wrong codes. They now use the standard Philips channel codes.

## v0.1.6 (2026-10-18)

A security check of the whole app. Remotes, buttons and settings work exactly as before.

### Security

- **Imported files are checked before they're used.** Flipper `.ir` files and backups bigger than 4 MB are refused straight away ("That file is too big") instead of being loaded into memory, so a huge or broken file can't freeze or crash the app.
- **Limits on what a file can contain.** An import keeps at most 500 signals per `.ir` file, 500 remotes per backup and 500 buttons per remote. Names are cut to a sensible length and can't contain hidden control characters or line breaks.
- **Only codes your phone can actually send are kept.** Raw and Pronto codes from files are checked for a sane carrier frequency (10 to 500 kHz), at most 2,048 timings, and a total length of two seconds or less (Android's own limit). Codes that fail are listed as skipped instead of being saved and failing later.
- **Backups can't clash with your remotes.** Every remote and button in a restored backup gets a fresh id if its id is missing, malformed or already in use, and files that aren't BeamCtrl backups are rejected.
- **Exported `.ir` files can't be tampered with through a button name.** Line breaks in remote and button names are removed on export, so a name can't add extra (fake) signals to the file you share.
- **Your saved remotes are never silently wiped.** If the remotes file on the phone can't be read, it's now kept aside instead of being overwritten by the next change.
- **Android backup is end-to-end encrypted only.** Remotes and settings go into your Google backup only when the phone has a screen lock (so the backup is encrypted), and still move over in a phone-to-phone transfer.
- **No internet access, guaranteed.** BeamCtrl never goes online; the app now explicitly removes the internet and network-state permissions so no library can add them. The only permission it asks for is the IR blaster.

## v0.1.5 (2026-10-18)

- Version numbers are now plain, with no build number on the end, and a new version only comes out when something in the app actually changes. Nothing else in the app has changed.

## v0.1.2 (2026-10-17)

First release.

- **Remotes tab** with a TV-style remote and an edit mode to arrange your own buttons
- **Brand remotes** for Samsung, LG, Sony, Philips and Vizio, with a brand finder
- **Flipper Zero `.ir` import and export**
- Supports NEC, Samsung, Sony, RC5, RC6, Pronto and raw IR codes
- Settings and JSON backup of your remotes
- Same design as the other Ctrl apps
