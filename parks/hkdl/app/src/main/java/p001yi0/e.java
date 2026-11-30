package p001yi0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import xh0.b;
import xh0.c;
import xh0.d;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0013"}, d2 = {"Lyi0/e;", "Lxh0/c;", "Landroid/content/Context;", "appContext", "", "organizationId", "developerName", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Lxh0/d;", "a", "Lxh0/d;", "b", "()Lxh0/d;", "conversationStore", "Lxh0/b;", "Lxh0/b;", "()Lxh0/b;", "conversationEntryStore", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d conversationStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final b conversationEntryStore;

    public e(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(str, "organizationId");
        Intrinsics.checkNotNullParameter(str2, "developerName");
        this.conversationStore = f.INSTANCE.a(context, str, str2);
        this.conversationEntryStore = c.Companion.b(c.INSTANCE, context, getConversationStore(), null, 4, null);
    }

    @Override // xh0.c
    /* JADX INFO: renamed from: a, reason: from getter */
    public b getConversationEntryStore() {
        return this.conversationEntryStore;
    }

    @Override // xh0.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public d getConversationStore() {
        return this.conversationStore;
    }
}
