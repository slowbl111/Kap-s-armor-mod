package dev.noodle.inventoryarmorhide;

public final class ArmorPreviewState {
    private static boolean renderingInventoryPreview;
    private static boolean enabled = true;

    private ArmorPreviewState() {}

    public static boolean isRenderingInventoryPreview() { return renderingInventoryPreview; }
    public static void setRenderingInventoryPreview(boolean value) { renderingInventoryPreview = value; }
    public static boolean isEnabled() { return enabled; }
    public static void setEnabled(boolean value) { enabled = value; }
    public static void toggle() { enabled = !enabled; }
}
