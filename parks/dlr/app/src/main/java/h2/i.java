package h2;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001\u0018BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\u001e\u0010#R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\u001c\u0010#R\u0011\u0010&\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010\u001bR\u0011\u0010'\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b \u0010\u001b¨\u0006("}, d2 = {"Lh2/i;", "", "", "left", "top", "right", "bottom", "Lh2/a;", "topLeftCornerRadius", "topRightCornerRadius", "bottomRightCornerRadius", "bottomLeftCornerRadius", "<init>", "(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "e", "()F", "b", "g", "c", "f", "d", "J", "h", "()J", "i", "j", "width", "height", "ui-geometry"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRect\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,423:1\n53#2:424\n48#2:427\n53#2:430\n48#2:433\n48#2:436\n53#2:439\n48#2:446\n53#2:449\n48#2:456\n53#2:459\n48#2:466\n53#2:469\n48#2:484\n53#2:488\n48#2:492\n53#2:496\n48#2:497\n53#2:500\n48#2:506\n53#2:510\n48#2:514\n53#2:518\n48#2:519\n53#2:522\n48#2:528\n53#2:532\n48#2:536\n53#2:540\n48#2:541\n53#2:544\n48#2:550\n53#2:554\n48#2:558\n53#2:562\n48#2:563\n53#2:566\n48#2:569\n53#2:572\n48#2:574\n48#2:577\n53#2:580\n70#3:425\n60#3:428\n70#3:431\n60#3:434\n60#3:437\n70#3:440\n53#3,3:443\n60#3:447\n70#3:450\n53#3,3:453\n60#3:457\n70#3:460\n53#3,3:463\n60#3:467\n70#3:470\n53#3,3:473\n60#3:477\n70#3:480\n60#3:482\n70#3:486\n60#3:490\n70#3:494\n60#3:498\n70#3:501\n60#3:504\n70#3:508\n60#3:512\n70#3:516\n60#3:520\n70#3:523\n60#3:526\n70#3:530\n60#3:534\n70#3:538\n60#3:542\n70#3:545\n60#3:548\n70#3:552\n60#3:556\n70#3:560\n60#3:564\n70#3:567\n60#3:570\n70#3:573\n60#3:575\n60#3:578\n70#3:581\n22#4:426\n22#4:429\n22#4:432\n22#4:435\n22#4:438\n22#4:441\n22#4:448\n22#4:451\n22#4:458\n22#4:461\n22#4:468\n22#4:471\n22#4:478\n22#4:483\n22#4:487\n22#4:491\n22#4:495\n22#4:499\n22#4:502\n22#4:505\n22#4:509\n22#4:513\n22#4:517\n22#4:521\n22#4:524\n22#4:527\n22#4:531\n22#4:535\n22#4:539\n22#4:543\n22#4:546\n22#4:549\n22#4:553\n22#4:557\n22#4:561\n22#4:565\n22#4:568\n22#4:571\n22#4:576\n22#4:579\n22#4:582\n33#5:442\n33#5:452\n33#5:462\n33#5:472\n65#6:476\n69#6:479\n65#6:481\n69#6:485\n65#6:489\n69#6:493\n65#6:503\n69#6:507\n65#6:511\n69#6:515\n65#6:525\n69#6:529\n65#6:533\n69#6:537\n65#6:547\n69#6:551\n65#6:555\n69#6:559\n*S KotlinDebug\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRect\n*L\n73#1:424\n74#1:427\n76#1:430\n78#1:433\n87#1:436\n88#1:439\n92#1:446\n93#1:449\n97#1:456\n98#1:459\n102#1:466\n103#1:469\n149#1:484\n150#1:488\n152#1:492\n153#1:496\n154#1:497\n155#1:500\n157#1:506\n158#1:510\n160#1:514\n161#1:518\n162#1:519\n163#1:522\n165#1:528\n166#1:532\n168#1:536\n169#1:540\n170#1:541\n171#1:544\n173#1:550\n174#1:554\n176#1:558\n177#1:562\n178#1:563\n179#1:566\n203#1:569\n203#1:572\n204#1:574\n206#1:577\n207#1:580\n73#1:425\n74#1:428\n76#1:431\n78#1:434\n87#1:437\n88#1:440\n86#1:443,3\n92#1:447\n93#1:450\n91#1:453,3\n97#1:457\n98#1:460\n96#1:463,3\n102#1:467\n103#1:470\n101#1:473,3\n135#1:477\n135#1:480\n149#1:482\n150#1:486\n152#1:490\n153#1:494\n154#1:498\n155#1:501\n157#1:504\n158#1:508\n160#1:512\n161#1:516\n162#1:520\n163#1:523\n165#1:526\n166#1:530\n168#1:534\n169#1:538\n170#1:542\n171#1:545\n173#1:548\n174#1:552\n176#1:556\n177#1:560\n178#1:564\n179#1:567\n203#1:570\n203#1:573\n204#1:575\n206#1:578\n207#1:581\n73#1:426\n74#1:429\n76#1:432\n78#1:435\n87#1:438\n88#1:441\n92#1:448\n93#1:451\n97#1:458\n98#1:461\n102#1:468\n103#1:471\n135#1:478\n149#1:483\n150#1:487\n152#1:491\n153#1:495\n154#1:499\n155#1:502\n157#1:505\n158#1:509\n160#1:513\n161#1:517\n162#1:521\n163#1:524\n165#1:527\n166#1:531\n168#1:535\n169#1:539\n170#1:543\n171#1:546\n173#1:549\n174#1:553\n176#1:557\n177#1:561\n178#1:565\n179#1:568\n203#1:571\n204#1:576\n206#1:579\n207#1:582\n86#1:442\n91#1:452\n96#1:462\n101#1:472\n135#1:476\n135#1:479\n149#1:481\n150#1:485\n152#1:489\n153#1:493\n157#1:503\n158#1:507\n160#1:511\n161#1:515\n165#1:525\n166#1:529\n168#1:533\n169#1:537\n173#1:547\n174#1:551\n176#1:555\n177#1:559\n*E\n"})
public final /* data */ class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final i f12073j = j.e(0.0f, 0.0f, 0.0f, 0.0f, a.INSTANCE.a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float left;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float top;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float right;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float bottom;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long topLeftCornerRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long topRightCornerRadius;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long bottomRightCornerRadius;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long bottomLeftCornerRadius;

    public /* synthetic */ i(float f6, float f7, float f8, float f9, long j6, long j7, long j8, long j9, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, j6, j7, j8, j9);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBottomLeftCornerRadius() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getBottomRightCornerRadius() {
        return this.bottomRightCornerRadius;
    }

    public final float d() {
        return this.bottom - this.top;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof i)) {
            return false;
        }
        i iVar = (i) other;
        return Float.compare(this.left, iVar.left) == 0 && Float.compare(this.top, iVar.top) == 0 && Float.compare(this.right, iVar.right) == 0 && Float.compare(this.bottom, iVar.bottom) == 0 && a.c(this.topLeftCornerRadius, iVar.topLeftCornerRadius) && a.c(this.topRightCornerRadius, iVar.topRightCornerRadius) && a.c(this.bottomRightCornerRadius, iVar.bottomRightCornerRadius) && a.c(this.bottomLeftCornerRadius, iVar.bottomLeftCornerRadius);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getTopLeftCornerRadius() {
        return this.topLeftCornerRadius;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.right)) * 31) + Float.hashCode(this.bottom)) * 31) + a.f(this.topLeftCornerRadius)) * 31) + a.f(this.topRightCornerRadius)) * 31) + a.f(this.bottomRightCornerRadius)) * 31) + a.f(this.bottomLeftCornerRadius);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getTopRightCornerRadius() {
        return this.topRightCornerRadius;
    }

    public final float j() {
        return this.right - this.left;
    }

    @NotNull
    public String toString() {
        long j6 = this.topLeftCornerRadius;
        long j7 = this.topRightCornerRadius;
        long j8 = this.bottomRightCornerRadius;
        long j9 = this.bottomLeftCornerRadius;
        String str = b.a(this.left, 1) + ", " + b.a(this.top, 1) + ", " + b.a(this.right, 1) + ", " + b.a(this.bottom, 1);
        if (!a.c(j6, j7) || !a.c(j7, j8) || !a.c(j8, j9)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) a.g(j6)) + ", topRight=" + ((Object) a.g(j7)) + ", bottomRight=" + ((Object) a.g(j8)) + ", bottomLeft=" + ((Object) a.g(j9)) + ')';
        }
        int i6 = (int) (j6 >> 32);
        int i7 = (int) (j6 & 4294967295L);
        if (Float.intBitsToFloat(i6) == Float.intBitsToFloat(i7)) {
            return "RoundRect(rect=" + str + ", radius=" + b.a(Float.intBitsToFloat(i6), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + b.a(Float.intBitsToFloat(i6), 1) + ", y=" + b.a(Float.intBitsToFloat(i7), 1) + ')';
    }

    private i(float f6, float f7, float f8, float f9, long j6, long j7, long j8, long j9) {
        this.left = f6;
        this.top = f7;
        this.right = f8;
        this.bottom = f9;
        this.topLeftCornerRadius = j6;
        this.topRightCornerRadius = j7;
        this.bottomRightCornerRadius = j8;
        this.bottomLeftCornerRadius = j9;
    }
}
