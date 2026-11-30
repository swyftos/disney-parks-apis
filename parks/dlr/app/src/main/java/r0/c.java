package r0;

import android.view.textclassifier.TextClassification;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import s0.TextContextMenuItem;
import s0.TextContextMenuRemoteActionItem;
import s0.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aD\u0010\f\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0011\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lr0/a;", "", "key", "", "label", "", "leadingIcon", "Lkotlin/Function1;", "Ls0/g;", "", "Lkotlin/ExtensionFunctionType;", "onClick", "a", "(Lr0/a;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "Landroid/view/textclassifier/TextClassification;", "textClassification", "index", "c", "(Lr0/a;Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final void a(@NotNull a aVar, @NotNull Object obj, @NotNull String str, int i6, @NotNull Function1<? super g, Unit> function1) {
        aVar.a(new TextContextMenuItem(obj, str, i6, function1));
    }

    public static /* synthetic */ void b(a aVar, Object obj, String str, int i6, Function1 function1, int i7, Object obj2) {
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        a(aVar, obj, str, i6, function1);
    }

    public static final void c(@NotNull a aVar, @NotNull Object obj, @NotNull TextClassification textClassification, int i6) {
        aVar.a(new TextContextMenuRemoteActionItem(obj, textClassification, i6));
    }
}
