package dev.noodle.inventoryarmorhide;

public final class ArmorPreviewState {
    private static boolean renderingInventoryPreview;

    private ArmorPreviewState() {
    }

    public static boolean isRenderingInventoryPreview() {
        return renderingInventoryPreview;
    }

    public static void setRenderingInventoryPreview(boolean value) {
        renderingInventoryPreview = value;
    }
}
