package xq;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lxq/f;", "Ljava/io/Serializable;", "", NotificationCenterActivity.NOTIFICATION_ID, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "order", "I", "b", "()I", "title", "c", "inlineMessage", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class f implements Serializable {
    private final String id;
    private final String inlineMessage;
    private final int order;
    private final String title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getInlineMessage() {
        return this.inlineMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final String getId() {
        return this.id;
    }
}
