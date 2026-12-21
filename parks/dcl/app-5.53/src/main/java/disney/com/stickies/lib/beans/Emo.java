package disney.com.stickies.lib.beans;

import android.text.Spannable;
import android.text.TextUtils;
import com.braze.models.FeatureFlag;
import com.braze.models.inappmessage.InAppMessageBase;
import com.google.gson.annotations.SerializedName;
import disney.com.stickies.lib.parser.EmoParser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Emo implements Comparable<Emo> {
    private Category category;

    @SerializedName(FeatureFlag.ID)
    private String code;

    @SerializedName("title")
    private String name;

    @SerializedName("sort")
    private Integer sortNumber;

    @SerializedName(InAppMessageBase.ICON)
    private String url;

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public Category getCategory() {
        return this.category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override // java.lang.Comparable
    public int compareTo(Emo emo) {
        return this.sortNumber.compareTo(emo.sortNumber);
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.code);
    }

    public Spannable getSpannable(float f, int i) {
        if (isEmpty()) {
            return null;
        }
        return EmoParser.getEmoInstance().getSpannable(this, f, i);
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setSortNumber(Integer num) {
        this.sortNumber = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
