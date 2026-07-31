# Simple Paint App

A basic drawing application built with Java AWT.

## Features

- Draw freehand using mouse drag
- Choose between Red, Blue, Green, and Black
- Clear the canvas
- Drawing persists correctly across window resize, maximize, and minimize/restore (uses an offscreen buffer that's recreated on resize)

## Tech Stack

- Java AWT (`Frame`, `Graphics`, offscreen `Image` buffering)

## Running

```bash
javac PaintApp.java
java PaintApp
```
