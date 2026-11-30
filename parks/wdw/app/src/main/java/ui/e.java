package ui;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eBµ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n\u0012\b\b\u0002\u0010\u0017\u001a\u00020\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ¾\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b4\u0010!R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b;\u00103R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b)\u0010\u001dR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010%\u001a\u0004\b-\u0010\u001d\"\u0004\b<\u0010=R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00118\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b8\u0010@R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b+\u0010A\u001a\u0004\b>\u0010BR\u0017\u0010\u0015\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00105\u001a\u0004\bC\u00107R\"\u0010\u0016\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00105\u001a\u0004\bE\u00107\"\u0004\bF\u0010GR\u0017\u0010\u0017\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b:\u00107R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bC\u0010H\u001a\u0004\bD\u0010I¨\u0006J"}, d2 = {"Lui/e;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "id", "name", "parent", "Landroid/graphics/Rect;", "bounds", ResidentOffersDataFactory.EMPTY_STRING, "posZ", ResidentOffersDataFactory.EMPTY_STRING, "isVisible", ResidentOffersDataFactory.EMPTY_STRING, "childOrder", "viewAlpha", "background", "bitmap", ResidentOffersDataFactory.EMPTY_STRING, "children", "Lui/e$a;", "nodeType", "isClickable", "isEmptyOverlay", "excludeFromGestureRecognition", "Lsi/a;", "scrollWatcher", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lui/e;Landroid/graphics/Rect;FZIFLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lui/e$a;ZZZLsi/a;)V", "toString", "()Ljava/lang/String;", "a", "(Ljava/lang/String;Ljava/lang/String;Lui/e;Landroid/graphics/Rect;FZIFLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lui/e$a;ZZZLsi/a;)Lui/e;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "b", "j", "c", "Lui/e;", "l", "()Lui/e;", "d", "Landroid/graphics/Rect;", "e", "()Landroid/graphics/Rect;", "F", "m", "()F", "f", "Z", "r", "()Z", "g", "I", "h", "o", "setBitmap", "(Ljava/lang/String;)V", "k", "Ljava/util/List;", "()Ljava/util/List;", "Lui/e$a;", "()Lui/e$a;", "p", "n", "q", "setEmptyOverlay", "(Z)V", "Lsi/a;", "()Lsi/a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final e parent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Rect bounds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float posZ;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isVisible;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int childOrder;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final float viewAlpha;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private final String background;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private String bitmap;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final List<e> children;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final a nodeType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean isClickable;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isEmptyOverlay;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final boolean excludeFromGestureRecognition;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private final si.a scrollWatcher;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lui/e$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "a", "b", "c", "Lui/e$a$a;", "Lui/e$a$b;", "Lui/e$a$c;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: ui.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lui/e$a$a;", "Lui/e$a;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0320a extends a {

            @NotNull
            public static final C0320a a = new C0320a();

            private C0320a() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lui/e$a$b;", "Lui/e$a;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class b extends a {

            @NotNull
            public static final b a = new b();

            private b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"Lui/e$a$c;", "Lui/e$a;", ResidentOffersDataFactory.EMPTY_STRING, "columnCount", "<init>", "(I)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", ResidentOffersDataFactory.EMPTY_STRING, "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "I", "getColumnCount", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class c extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int columnCount;

            public c(int i) {
                super(null);
                this.columnCount = i;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof c) && this.columnCount == ((c) other).columnCount;
            }

            public int hashCode() {
                return Integer.hashCode(this.columnCount);
            }

            @NotNull
            public String toString() {
                return "VerticalLazyContainer(columnCount=" + this.columnCount + ')';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public e() {
        this(null, null, null, null, 0.0f, false, 0, 0.0f, null, null, null, null, false, false, false, null, 65535, null);
    }

    @NotNull
    public final e a(String id, String name, e parent, Rect bounds, float posZ, boolean isVisible, int childOrder, float viewAlpha, String background, String bitmap, List<e> children, a nodeType, boolean isClickable, boolean isEmptyOverlay, boolean excludeFromGestureRecognition, si.a scrollWatcher) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(nodeType, "nodeType");
        return new e(id, name, parent, bounds, posZ, isVisible, childOrder, viewAlpha, background, bitmap, children, nodeType, isClickable, isEmptyOverlay, excludeFromGestureRecognition, scrollWatcher);
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBitmap() {
        return this.bitmap;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Rect getBounds() {
        return this.bounds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof e)) {
            return false;
        }
        e eVar = (e) other;
        return Intrinsics.areEqual(this.id, eVar.id) && Intrinsics.areEqual(this.name, eVar.name) && Intrinsics.areEqual(this.parent, eVar.parent) && Intrinsics.areEqual(this.bounds, eVar.bounds) && Float.compare(this.posZ, eVar.posZ) == 0 && this.isVisible == eVar.isVisible && this.childOrder == eVar.childOrder && Float.compare(this.viewAlpha, eVar.viewAlpha) == 0 && Intrinsics.areEqual(this.background, eVar.background) && Intrinsics.areEqual(this.bitmap, eVar.bitmap) && Intrinsics.areEqual(this.children, eVar.children) && Intrinsics.areEqual(this.nodeType, eVar.nodeType) && this.isClickable == eVar.isClickable && this.isEmptyOverlay == eVar.isEmptyOverlay && this.excludeFromGestureRecognition == eVar.excludeFromGestureRecognition && Intrinsics.areEqual(this.scrollWatcher, eVar.scrollWatcher);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getChildOrder() {
        return this.childOrder;
    }

    @NotNull
    public final List<e> g() {
        return this.children;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getExcludeFromGestureRecognition() {
        return this.excludeFromGestureRecognition;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = (this.name.hashCode() + (this.id.hashCode() * 31)) * 31;
        e eVar = this.parent;
        int iHashCode2 = (Float.hashCode(this.posZ) + ((this.bounds.hashCode() + ((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31)) * 31)) * 31;
        boolean z = this.isVisible;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode3 = (Float.hashCode(this.viewAlpha) + ((Integer.hashCode(this.childOrder) + ((iHashCode2 + r0) * 31)) * 31)) * 31;
        String str = this.background;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bitmap;
        int iHashCode5 = (this.nodeType.hashCode() + ((this.children.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        boolean z2 = this.isClickable;
        ?? r1 = z2;
        if (z2) {
            r1 = 1;
        }
        int i = (iHashCode5 + r1) * 31;
        boolean z3 = this.isEmptyOverlay;
        ?? r2 = z3;
        if (z3) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z4 = this.excludeFromGestureRecognition;
        int i3 = (i2 + (z4 ? 1 : z4)) * 31;
        si.a aVar = this.scrollWatcher;
        return i3 + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final a getNodeType() {
        return this.nodeType;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final e getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final float getPosZ() {
        return this.posZ;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final si.a getScrollWatcher() {
        return this.scrollWatcher;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final float getViewAlpha() {
        return this.viewAlpha;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsClickable() {
        return this.isClickable;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsEmptyOverlay() {
        return this.isEmptyOverlay;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ViewNode name: ");
        sb.append(this.name);
        sb.append(" parent: ");
        e eVar = this.parent;
        sb.append(eVar != null ? eVar.name : null);
        sb.append(" nodeType: ");
        sb.append(this.nodeType);
        sb.append(" bounds: ");
        sb.append(this.bounds);
        sb.append(" posZ: ");
        sb.append(this.posZ);
        sb.append(" isVisible: ");
        sb.append(this.isVisible);
        sb.append(" childOrder: ");
        sb.append(this.childOrder);
        sb.append(" viewAlpha: ");
        sb.append(this.viewAlpha);
        sb.append(" background: ");
        sb.append(this.background);
        sb.append(" childrenSize: ");
        sb.append(this.children.size());
        sb.append(" isClickable: ");
        sb.append(this.isClickable);
        sb.append(" isEmptyOverlay: ");
        sb.append(this.isEmptyOverlay);
        sb.append(" excludeFromGestureRecognition: ");
        sb.append(this.excludeFromGestureRecognition);
        sb.append(" viewScrollX: ");
        si.a aVar = this.scrollWatcher;
        sb.append(aVar != null ? Integer.valueOf(aVar.e()) : null);
        sb.append(" viewScrollY: ");
        si.a aVar2 = this.scrollWatcher;
        sb.append(aVar2 != null ? Integer.valueOf(aVar2.f()) : null);
        sb.append(' ');
        return sb.toString();
    }

    public e(String str, String str2, e eVar, Rect rect, float f, boolean z, int i, float f2, String str3, String str4, List<e> list, a aVar, boolean z2, boolean z3, boolean z4, si.a aVar2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(rect, "bounds");
        Intrinsics.checkNotNullParameter(list, "children");
        Intrinsics.checkNotNullParameter(aVar, "nodeType");
        this.id = str;
        this.name = str2;
        this.parent = eVar;
        this.bounds = rect;
        this.posZ = f;
        this.isVisible = z;
        this.childOrder = i;
        this.viewAlpha = f2;
        this.background = str3;
        this.bitmap = str4;
        this.children = list;
        this.nodeType = aVar;
        this.isClickable = z2;
        this.isEmptyOverlay = z3;
        this.excludeFromGestureRecognition = z4;
        this.scrollWatcher = aVar2;
    }

    public /* synthetic */ e(String str, String str2, e eVar, Rect rect, float f, boolean z, int i, float f2, String str3, String str4, List list, a aVar, boolean z2, boolean z3, boolean z4, si.a aVar2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i2 & 2) == 0 ? str2 : ResidentOffersDataFactory.EMPTY_STRING, (i2 & 4) != 0 ? null : eVar, (i2 & 8) != 0 ? new Rect() : rect, (i2 & 16) != 0 ? 0.0f : f, (i2 & 32) != 0 ? true : z, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? 1.0f : f2, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : str3, (i2 & 512) != 0 ? null : str4, (i2 & 1024) != 0 ? new ArrayList() : list, (i2 & RecyclerView.n.FLAG_MOVED) != 0 ? a.b.a : aVar, (i2 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? false : z2, (i2 & 8192) != 0 ? false : z3, (i2 & 16384) != 0 ? false : z4, (i2 & 32768) != 0 ? null : aVar2);
    }
}
