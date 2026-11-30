package disney.com.stickies.lib.beans;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class EmoLibrary {

    @SerializedName("emoticons")
    private Category[] categories;

    public String toString() {
        return String.valueOf(this.categories.length);
    }

    public Category[] getCategories() {
        return this.categories;
    }
}
