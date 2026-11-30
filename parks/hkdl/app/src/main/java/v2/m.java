package v2;

import androidx.compose.runtime.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000e\u001a\u00020\r2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R/\u0010\u0007\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lv2/m;", "Lv2/g;", "Lv2/c;", "key", "<init>", "(Lv2/c;)V", "T", "value", "", "d", "(Lv2/c;Ljava/lang/Object;)V", "b", "(Lv2/c;)Ljava/lang/Object;", "", "a", "(Lv2/c;)Z", "Lv2/c;", "", "<set-?>", "Lk1/o1;", "c", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/SingleLocalMap\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,237:1\n85#2:238\n117#2,2:239\n66#3,4:241\n66#3,4:245\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/SingleLocalMap\n*L\n44#1:238\n44#1:239,2\n51#1:241,4\n57#1:245,4\n*E\n"})
public final class m extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c<?> key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o1 value;

    public m(c<?> cVar) {
        super(null);
        this.key = cVar;
        this.value = k0.d(null, null, 2, null);
    }

    private final Object c() {
        return this.value.getValue();
    }

    private final void e(Object obj) {
        this.value.setValue(obj);
    }

    @Override // v2.g
    public boolean a(c<?> key) {
        return key == this.key;
    }

    @Override // v2.g
    public <T> T b(c<T> key) {
        if (!(key == this.key)) {
            t2.a.b("Check failed.");
        }
        T t6 = (T) c();
        if (t6 == null) {
            return null;
        }
        return t6;
    }

    public <T> void d(c<T> key, T value) {
        if (!(key == this.key)) {
            t2.a.b("Check failed.");
        }
        e(value);
    }
}
