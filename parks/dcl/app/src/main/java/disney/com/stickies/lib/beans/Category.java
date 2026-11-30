package disney.com.stickies.lib.beans;

import android.text.Spannable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import disney.com.stickies.lib.parser.EmoParser;

/* JADX INFO: loaded from: classes3.dex */
public class Category implements Comparable<Category> {

    @SerializedName("children")
    private Emo[] emos;

    @SerializedName("id")
    private String id;

    @SerializedName("title")
    private String name;

    @SerializedName("sort")
    private Integer sortNumber;

    @SerializedName("icon")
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
