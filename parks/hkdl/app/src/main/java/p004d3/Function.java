package p004d3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d3.c0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Function;", "", "T", "Ld3/a;", "parentValue", "childValue", "a", "(Ld3/a;Ld3/a;)Ld3/a;"}, k = 3, mv = {2, 0, 0})
public final class Function extends Lambda implements Function2<AccessibilityAction<kotlin.Function<? extends Boolean>>, AccessibilityAction<kotlin.Function<? extends Boolean>>, AccessibilityAction<kotlin.Function<? extends Boolean>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function f11771a = new Function();

    public Function() {
        super(2);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AccessibilityAction<kotlin.Function<? extends Boolean>> invoke(AccessibilityAction<kotlin.Function<? extends Boolean>> accessibilityAction, AccessibilityAction<kotlin.Function<? extends Boolean>> accessibilityAction2) {
        String label;
        kotlin.Function functionA;
        if (accessibilityAction == null || (label = accessibilityAction.getLabel()) == null) {
            label = accessibilityAction2.getLabel();
        }
        if (accessibilityAction == null || (functionA = accessibilityAction.a()) == null) {
            functionA = accessibilityAction2.a();
        }
        return new AccessibilityAction<>(label, functionA);
    }
}
