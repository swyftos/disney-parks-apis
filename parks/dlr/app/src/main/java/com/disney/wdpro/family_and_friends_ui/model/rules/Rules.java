package com.disney.wdpro.family_and_friends_ui.model.rules;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.model.rules.Rules;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.google.common.collect.q1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/rules/Rules;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "rulesMap", "", "Landroid/widget/TextView;", "", "Lcom/disney/wdpro/family_and_friends_ui/model/rules/Rule;", "addRule", "textView", "rule", "validate", "", "clearErrors", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rules.kt\ncom/disney/wdpro/family_and_friends_ui/model/rules/Rules\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n1869#2,2:41\n1869#2,2:43\n*S KotlinDebug\n*F\n+ 1 Rules.kt\ncom/disney/wdpro/family_and_friends_ui/model/rules/Rules\n*L\n37#1:41,2\n25#1:43,2\n*E\n"})
public final class Rules {

    @NotNull
    private final Context context;

    @NotNull
    private final Map<TextView, List<Rule>> rulesMap;

    public Rules(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        HashMap mapT = q1.t();
        Intrinsics.checkNotNullExpressionValue(mapT, "newHashMap(...)");
        this.rulesMap = mapT;
    }

    private final void clearErrors() {
        Iterator<T> it = this.rulesMap.keySet().iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setError(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit validate$lambda$0(Rules rules, Ref.BooleanRef booleanRef, TextView textView, List list) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(list, "rules");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Rule rule = (Rule) it.next();
            CharSequence text = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (!rule.validate(text)) {
                textView.setError(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(rules.context, rule.getMessageResId(), new String[0]));
                booleanRef.element = false;
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Rules addRule(@NotNull TextView textView, @NotNull Rule rule) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(rule, "rule");
        List<Rule> list = this.rulesMap.get(textView);
        if (list != null) {
            list.add(rule);
            return this;
        }
        this.rulesMap.put(textView, CollectionsKt.mutableListOf(new Rule[]{rule}));
        return this;
    }

    public final boolean validate() {
        clearErrors();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Map<TextView, List<Rule>> map = this.rulesMap;
        final Function2 function2 = new Function2() { // from class: xo.a
            public final Object invoke(Object obj, Object obj2) {
                return Rules.validate$lambda$0(this.a, booleanRef, (TextView) obj, (List) obj2);
            }
        };
        map.forEach(new BiConsumer() { // from class: xo.b
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                function2.invoke(obj, obj2);
            }
        });
        return booleanRef.element;
    }
}
