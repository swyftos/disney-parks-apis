package q2;

import android.view.MotionEvent;
import com.baidu.location.LocationClient;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u001c\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u001b\u0010\fR*\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010!R\u0013\u0010%\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010$¨\u0006&"}, d2 = {"Lq2/o;", "", "", "Lq2/a0;", "changes", "Lq2/h;", "internalPointerEvent", "<init>", "(Ljava/util/List;Lq2/h;)V", "(Ljava/util/List;)V", "Lq2/s;", "a", "()I", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Lq2/h;", "e", "()Lq2/h;", "", "I", "d", "classification", "Lq2/n;", "buttons", "Lq2/n0;", "getKeyboardModifiers-k7X9c1A", "keyboardModifiers", "value", "f", "g", "h", "(I)V", "type", "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "motionEvent", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerEvent.android.kt\nandroidx/compose/ui/input/pointer/PointerEvent\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,255:1\n35#2,5:256\n35#2,5:261\n*S KotlinDebug\n*F\n+ 1 PointerEvent.android.kt\nandroidx/compose/ui/input/pointer/PointerEvent\n*L\n125#1:256,5\n147#1:261,5\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<PointerInputChange> changes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h internalPointerEvent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int classification;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int buttons;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int keyboardModifiers;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int type;

    public o(List<PointerInputChange> list, h hVar) {
        this.changes = list;
        this.internalPointerEvent = hVar;
        MotionEvent motionEventF = f();
        this.classification = motionEventF != null ? motionEventF.getClassification() : 0;
        MotionEvent motionEventF2 = f();
        this.buttons = n.a(motionEventF2 != null ? motionEventF2.getButtonState() : 0);
        MotionEvent motionEventF3 = f();
        this.keyboardModifiers = n0.b(motionEventF3 != null ? motionEventF3.getMetaState() : 0);
        this.type = a();
    }

    private final int a() {
        MotionEvent motionEventF = f();
        if (motionEventF == null) {
            List<PointerInputChange> list = this.changes;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                PointerInputChange pointerInputChange = list.get(i6);
                if (p.d(pointerInputChange)) {
                    return s.INSTANCE.e();
                }
                if (p.b(pointerInputChange)) {
                    return s.INSTANCE.d();
                }
            }
            return s.INSTANCE.c();
        }
        int actionMasked = motionEventF.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return s.INSTANCE.f();
                        case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                            return s.INSTANCE.a();
                        case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                            return s.INSTANCE.b();
                        default:
                            return s.INSTANCE.g();
                    }
                }
                return s.INSTANCE.c();
            }
            return s.INSTANCE.e();
        }
        return s.INSTANCE.d();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getButtons() {
        return this.buttons;
    }

    public final List<PointerInputChange> c() {
        return this.changes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final h getInternalPointerEvent() {
        return this.internalPointerEvent;
    }

    public final MotionEvent f() {
        h hVar = this.internalPointerEvent;
        if (hVar != null) {
            return hVar.c();
        }
        return null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final void h(int i6) {
        this.type = i6;
    }

    public o(List<PointerInputChange> list) {
        this(list, null);
    }
}
