package com.disney.wdpro.ma.orion.ui.experiences.views;

import android.graphics.drawable.StateListDrawable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B0\u0012'\b\u0002\u0010\u0002\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0004H\u0014R-\u0010\u0002\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/views/CustomStateListDrawable;", "Landroid/graphics/drawable/StateListDrawable;", "onStateChangeTask", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "stateSet", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onStateChange", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomStateListDrawable extends StateListDrawable {
    public static final int $stable = 8;

    @Nullable
    private final Function1<int[], Unit> onStateChangeTask;

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomStateListDrawable() {
        Function1 function1 = null;
        this(function1, 1, function1);
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    protected boolean onStateChange(@NotNull int[] stateSet) {
        Intrinsics.checkNotNullParameter(stateSet, "stateSet");
        Function1<int[], Unit> function1 = this.onStateChangeTask;
        if (function1 != null) {
            function1.invoke(stateSet);
        }
        return super.onStateChange(stateSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CustomStateListDrawable(@Nullable Function1<? super int[], Unit> function1) {
        this.onStateChangeTask = function1;
    }

    public /* synthetic */ CustomStateListDrawable(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }
}
