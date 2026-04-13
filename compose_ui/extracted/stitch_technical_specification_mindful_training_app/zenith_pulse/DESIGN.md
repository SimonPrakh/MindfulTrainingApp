# Design System Document: Mindful Precision

## 1. Overview & Creative North Star
**Creative North Star: "The Digital Sanctuary"**

This design system is not a utility; it is a destination. For a mindful fitness experience, the UI must act as a calming breath—quiet, expansive, and intentional. We reject the "busy" dashboard aesthetic of traditional fitness apps in favor of **High-End Editorial Minimalism**. 

The system breaks the "template" look by utilizing significant negative space (using our 16 and 20 spacing tokens) and a sophisticated layering of surfaces. By prioritizing typography scales and tonal shifts over borders and lines, we create a layout that feels organic and fluid. The focus is on *tranquility through precision*.

---

## 2. Colors & Surface Philosophy
The palette is rooted in OLED-efficient depths and ethereal, minty highlights. It is designed to feel "expensive" through restraint.

### The "No-Line" Rule
**Strict Mandate:** Designers are prohibited from using 1px solid borders to define sections or containers. 
*   **The Alternative:** Boundaries must be defined solely through background color shifts. For example, a `surface-container-low` component should sit on a `surface` background. The transition between these hex codes provides all the "edge" a sophisticated UI requires.

### Surface Hierarchy & Nesting
Treat the interface as physical layers of "Smart Glass."
*   **Base Layer:** `surface` (#131313) or `surface-container-lowest` (#0E0E0E) for maximum OLED efficiency.
*   **Card Layer:** Use `surface-container` (#1F1F1F) for primary content blocks.
*   **Interaction Layer:** Use `surface-bright` (#393939) for hover states or active selection indicators.

### The "Glass & Gradient" Rule
To elevate the "Mindful" aspect, use **Glassmorphism** for floating elements (e.g., navigation bars or floating action buttons). 
*   **Implementation:** Use `surface` at 60% opacity with a `backdrop-blur` of 20px. 
*   **Signature Textures:** Apply the primary gradient (`linear-gradient(135deg, #4FD1C5 0%, #319795 100%)`) exclusively to high-value actions. This creates a visual "glow" that guides the eye without overwhelming the senses.

---

## 3. Typography
We utilize a pairing of **Manrope** (for high-impact data and headlines) and **Inter** (for functional reading).

*   **Display & Headline (Manrope):** These are the "hero" moments. Use `display-lg` (3.5rem) for timers and `headline-lg` (2rem) for workout titles. The tracking should be slightly tight (-0.02em) to feel modern and authoritative.
*   **Body & Title (Inter):** These handle the functional weight. Use `body-lg` (1rem) for instructions. The generous line height of Inter ensures that even in dark mode, the "halation" effect (text bleeding into black) is minimized, maintaining legibility.
*   **Hierarchical Impact:** Use `label-md` in `primary` color (#6FEEE1) for small metadata tags to provide a rhythmic "pop" of color against the dark slate surfaces.

---

## 4. Elevation & Depth
Depth is a psychological cue for focus. In this system, we use **Tonal Layering** instead of structural lines.

*   **The Layering Principle:** Stack `surface-container-high` on top of `surface-container` to indicate a "lifted" state. The difference in tonal value is enough to signify hierarchy to the human eye without creating visual clutter.
*   **Ambient Shadows:** For floating modals, use a "Shadow-Glow."
    *   **Blur:** 40px - 60px.
    *   **Opacity:** 4-8%.
    *   **Color:** Use a tinted version of `primary` (#6FEEE1) rather than black to simulate a soft, ambient light emitting from the aqua accents.
*   **The "Ghost Border" Fallback:** If a border is required for accessibility, use `outline-variant` (#3C4947) at **15% opacity**. It should be felt, not seen.

---

## 5. Components

### Buttons
*   **Primary:** Uses the aqua-mint gradient. 16px (`xl`) corner radius. Text is `on-primary` (#003733) for high contrast.
*   **Secondary:** Ghost-style. No fill, only a "Ghost Border" (15% opacity `outline-variant`).
*   **Tertiary:** Plain text with `title-sm` styling and a trailing chevron.

### Cards & Accordions
*   **Mandate:** No dividers. Use `spacing-5` (1.7rem) to separate internal card content.
*   **Accordion Blocks:** Use `surface-container-low` for the header and `surface-container-lowest` for the expanded content body to create a "recessed" feel when open.

### Mindful Progress Indicators
*   **Sliders:** The track should be `surface-variant`. The active fill is the primary gradient. The thumb should be a large, "squircle" shape (24px) for tactile ease.
*   **Timers:** Use `display-lg` typography. For mindful breathing exercises, the timer should pulse subtly—scaling from 100% to 102%—to mimic the expansion of the lungs.

### Selection Chips
*   **Unselected:** `surface-container-high` fill.
*   **Selected:** `primary-container` (#4FD1C5) fill with `on-primary-container` text.

---

## 6. Do’s and Don’ts

### Do:
*   **Do** embrace asymmetry. A card that is slightly wider than the one below it can create an editorial, high-end feel.
*   **Do** use "Breathing Room." If you think there is enough margin, add 0.7rem more (use the next step in the spacing scale).
*   **Do** use `primary` for data visualization. It should be the only "bright" color on the screen.

### Don't:
*   **Don't** use 100% white text on a pure black background. Use `on-surface` (#E2E2E2) to reduce eye strain.
*   **Don't** use sharp corners. Everything must adhere to the `xl` (1.5rem / 24px) or `lg` (1rem / 16px) rounding to maintain the "Soft Minimalism" aesthetic.
*   **Don't** use standard drop shadows. If it looks like a default CSS shadow, it is too heavy. Lighten it.