package org.tensorflow.lite.support.label;

import java.util.Objects;
import org.tensorflow.lite.annotations.UsedByReflection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@UsedByReflection
public final class Category {
    private final String displayName;
    private final int index;
    private final String label;
    private final float score;

    @UsedByReflection
    public static Category create(String label, String displayName, float score, int index) {
        return new Category(label, displayName, score, index);
    }

    @UsedByReflection
    public static Category create(String label, String displayName, float score) {
        return new Category(label, displayName, score, -1);
    }

    @UsedByReflection
    public Category(String label, float score) {
        this(label, "", score, -1);
    }

    private Category(String label, String displayName, float score, int index) {
        this.label = label;
        this.displayName = displayName;
        this.score = score;
        this.index = index;
    }

    public String getLabel() {
        return this.label;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public float getScore() {
        return this.score;
    }

    public int getIndex() {
        return this.index;
    }

    public boolean equals(Object o) {
        if (o instanceof Category) {
            Category category = (Category) o;
            if (category.getLabel().equals(this.label) && category.getDisplayName().equals(this.displayName) && Math.abs(category.getScore() - this.score) < 1.0E-6f && category.getIndex() == this.index) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.label, this.displayName, Float.valueOf(this.score), Integer.valueOf(this.index));
    }

    public String toString() {
        return "<Category \"" + this.label + "\" (displayName=" + this.displayName + " score=" + this.score + " index=" + this.index + ")>";
    }
}
