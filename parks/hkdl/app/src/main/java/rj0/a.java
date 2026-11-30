package rj0;

import android.net.Uri;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.venuenext.vnlocationservice.Analytics;
import i2.j;
import i2.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rb.q;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lrj0/a;", "Llb/c;", "Landroid/net/Uri;", "", "<init>", "()V", Analytics.DataStore.COLUMN, "Lrb/q;", "options", "b", "(Landroid/net/Uri;Lrb/q;)Ljava/lang/Object;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements lb.c<Uri, Object> {
    public static final a a = new a();

    private a() {
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object a(Uri data, q options) {
        Intrinsics.checkNotNullParameter(data, Analytics.DataStore.COLUMN);
        Intrinsics.checkNotNullParameter(options, "options");
        return Intrinsics.areEqual(j.j(options.c(), data), FileAsset.PdfAsset.PdfMimeType.PDF.getValue()) ? y.h(data, 0) : data;
    }
}
