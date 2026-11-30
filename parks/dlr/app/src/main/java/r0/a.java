package r0;

import androidx.collection.q0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s0.TextContextMenuData;
import s0.f;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0016"}, d2 = {"Lr0/a;", "", "<init>", "()V", "Ls0/c;", "c", "()Ls0/c;", "Lkotlin/Function1;", "Ls0/b;", "", "filter", "", "b", "(Lkotlin/jvm/functions/Function1;)V", "component", "a", "(Ls0/b;)V", "d", "Landroidx/collection/q0;", "Landroidx/collection/q0;", "components", "filters", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextContextMenuBuilderScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuBuilderScope.kt\nandroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n+ 4 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,101:1\n1516#2:102\n1516#2:103\n1516#2:104\n287#3,4:105\n98#3,2:109\n287#3,4:111\n100#3,4:115\n292#3:119\n104#3:120\n292#3:123\n465#3:124\n80#3:125\n80#3:126\n919#4,2:121\n919#4,2:127\n919#4,2:129\n919#4,2:131\n*S KotlinDebug\n*F\n+ 1 TextContextMenuBuilderScope.kt\nandroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope\n*L\n34#1:102\n35#1:103\n45#1:104\n49#1:105,4\n58#1:109,2\n58#1:111,4\n58#1:115,4\n58#1:119\n58#1:120\n49#1:123\n65#1:124\n65#1:125\n67#1:126\n60#1:121,2\n83#1:127,2\n87#1:129,2\n95#1:131,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q0<s0.b> components = new q0<>(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q0<Function1<s0.b, Boolean>> filters = new q0<>(0, 1, null);

    public final void a(@NotNull s0.b component) {
        this.components.n(component);
    }

    public final void b(@NotNull Function1<? super s0.b, Boolean> filter) {
        this.filters.n(filter);
    }

    @NotNull
    public final TextContextMenuData c() {
        q0 q0Var = new q0(0, 1, null);
        q0<s0.b> q0Var2 = this.components;
        Object[] objArr = q0Var2.content;
        int i6 = q0Var2._size;
        boolean z5 = true;
        s0.b bVar = null;
        for (int i7 = 0; i7 < i6; i7++) {
            s0.b bVar2 = (s0.b) objArr[i7];
            if (!z5 || bVar2 != f.f21642b) {
                if (b.a(bVar2) && b.a(bVar)) {
                    z5 = false;
                } else {
                    if (!b.a(bVar2)) {
                        q0<Function1<s0.b, Boolean>> q0Var3 = this.filters;
                        Object[] objArr2 = q0Var3.content;
                        int i8 = q0Var3._size;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i8) {
                                if (((Boolean) ((Function1) objArr2[i9]).invoke(bVar2)).booleanValue()) {
                                    i9++;
                                } else {
                                    z5 = false;
                                }
                            }
                        }
                    }
                    q0Var.n(bVar2);
                    z5 = false;
                    bVar = bVar2;
                }
            }
        }
        if (b.a((s0.b) (q0Var.g() ? null : q0Var.content[q0Var._size - 1]))) {
            q0Var.B(q0Var._size - 1);
        }
        return new TextContextMenuData(q0Var.s());
    }

    public final void d() {
        this.components.n(f.f21642b);
    }
}
