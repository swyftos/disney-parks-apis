package disney.com.stickies.lib.beans;

import android.text.Spannable;
import android.text.TextUtils;
import com.braze.models.FeatureFlag;
import com.braze.models.inappmessage.InAppMessageBase;
import com.google.gson.annotations.SerializedName;
import disney.com.stickies.lib.parser.EmoParser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Category implements Comparable<Category> {

    @SerializedName("children")
    private Emo[] emos;

    @SerializedName(FeatureFlag.ID)
    private String id;

    @SerializedName("title")
    private String name;

    @SerializedName("sort")
    private Integer sortNumber;

    @SerializedName(InAppMessageBase.ICON)
    private String url;

    @Override // java.lang.Comparable
    public int compareTo(Category category) {
        return this.sortNumber.compareTo(category.sortNumber);
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public String getSelectedUrl() {
        return TextUtils.join("-tap.", this.url.split("\\."));
    }

    public Integer getSortNumber() {
        return this.sortNumber;
    }

    public Emo[] getEmos() {
        return this.emos;
    }

    public Spannable getSpannable(boolean z) {
        return EmoParser.getEmoInstance().getSpannable(this, z);
    }
}
