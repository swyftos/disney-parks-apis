package cx.ujet.android.markdown.tags.ol;

import com.braze.models.FeatureFlag;
import cx.ujet.android.markdown.tags.Mark;
import kotlin.Metadata;

/* JADX INFO: compiled from: NumberListItem.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcx/ujet/android/markdown/tags/ol/NumberListItem;", "Lcx/ujet/android/markdown/tags/Mark;", FeatureFlag.PROPERTIES_TYPE_NUMBER, "", "(I)V", "getNumber", "()I", "setNumber", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NumberListItem implements Mark {
    private int number;

    public NumberListItem(int i) {
        this.number = i;
    }

    public final int getNumber() {
        return this.number;
    }

    public final void setNumber(int i) {
        this.number = i;
    }
}
