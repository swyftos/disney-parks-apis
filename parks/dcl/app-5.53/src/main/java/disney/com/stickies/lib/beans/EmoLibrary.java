package disney.com.stickies.lib.beans;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
