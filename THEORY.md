## Mouse Events.

### In graphical applications, the user constantly interacts with the mouse:

- clicks
- movement
- hovering
- scrolling
- dragging

Swing must be able to respond to these actions.

---

**Problem**

If you use standard event handling interfaces:

- you need to write many methods
- the code becomes cumbersome
- often not all methods are needed

Example:

```java
jPanel.addMouseListener(new MouseListener() {
    
    public void mouseClicked(MouseEvent e) {}
    
    public void mousePressed(MouseEvent e) {}
    
    public void mouseReleased(MouseEvent e) {}
    
    public void mouseEntered(MouseEvent e) {}
    
    public void mouseExited(MouseEvent e) {}
});
```

Even if you only need one method, you need to implement them all.

---

### Solution — MouseAdapter

Swing provides a ready-made class:

```java
MouseAdapter
```

This is a special adapter with empty methods.

Therefore, you can override only the events you need.

Example:

```java
jPanel.addMouseListener(new MouseAdapter() {
    
    @Override
    public void mouseClicked(MouseEvent e) {
        jPanel.setBackground(Color.RED);
    }
});
```

---

### MouseListener

Used for basic mouse events.

| method | event |
| --- | --- |
| mouseClicked | click |
| mousePressed | button pressed |
| mouseReleased | button released |
| mouseEntered | cursor entered |
| mouseExited | cursor exited |

Example:

```java
panel.addMouseListener(new MouseAdapter() {
    
    @Override
    public void mouseEntered(MouseEvent e) {
        panel.setBackground(Color.YELLOW);
    }
    
    @Override
    public void mouseExited(MouseEvent e) {
        panel.setBackground(Color.WHITE);
    }
});
```

---

### MouseMotionListener

Used for mouse movement.

| method | value |
| --- | --- |
| mouseMoved | movement without holding down |
| mouseDragged | movement with the button held down |

Example:

```java
jFrame.addMouseMotionListener(new MouseAdapter() {
    
    @Override
    public void mouseMoved(MouseEvent e) {
        System.out.println(e.getX() + " " + e.getY());
    }
});
```

---

### MouseWheelListener

Used to scroll the mouse wheel.

Example:

```java
jPanel.addMouseWheelListener(e -> {
    //Shows how much and in which direction the mouse wheel has been scrolled.
    int rotation = e.getWheelRotation();
    
    System.out.println(rotation);
});
```

---

### Complete example — mouse coordinates

Idea:

- track mouse movement
- display coordinates

Component:

```java
JLabel label = new JLabel("x: 0 y: 0");
panel.add(label);

panel.addMouseMotionListener(new MouseMotionAdapter() {
    
    @Override
    public void mouseMoved(MouseEvent e) {
        
        int x = e.getX();
        int y = e.getY();
        
        label.setText("x: " + x + " y: " + y);
    }
});
```

---

### Mechanism comparison

| mechanism | purpose |
| --- | --- |
| MouseListener | clicks |
| MouseMotionListener | movement |
| MouseWheelListener | wheel |
| MouseAdapter | Simplified Operation |

---

**Conclusion**

Mouse events in Swing are built on the Event Model:

- Events (`MouseEvent`)
- Listeners (`Listeners`)
- Adapters (`Adapters`)
- Actions (`Actions`)

---
