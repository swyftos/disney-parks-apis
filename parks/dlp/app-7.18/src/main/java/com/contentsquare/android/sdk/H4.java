package com.contentsquare.android.sdk;

import androidx.recyclerview.widget.ItemTouchHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class H4 extends AbstractC0164e {
    public final int m;
    public final int n;
    public final int o;

    public static final class a extends AbstractC0164e.a<H4> {
        public int k;
        public int l;
        public final int m;

        public a() {
            super(5);
            this.m = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new H4(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H4(@NotNull a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.m = aVar.k;
        this.n = aVar.l;
        this.o = aVar.m;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        AbstractC0164e.l.i("Resize - Screen width: " + this.m + " - Screen height: " + this.n + " - Duration: " + this.o);
    }
}
