package com.disney.wdpro.support.views.flipcard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.facility.flex.animation.e;
import h70.g;
import h70.n;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class FlippableView extends FrameLayout {
    protected int backLayoutId;
    protected d80.a backView;
    private e.c flippedViewVisibilityNotifier;
    protected int frontLayoutId;
    protected d80.a frontView;
    private a listener;

    public interface a {
        void onBackCardFlipped();

        void onFrontCardFlipped();
    }

    public FlippableView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void d() {
        if (this.frontLayoutId == -1 || this.backLayoutId == -1) {
            return;
        }
        c(new BaseCard(getContext(), this.frontLayoutId), new BaseCard(getContext(), this.backLayoutId));
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.FlippableView, 0, 0);
        try {
            this.frontLayoutId = typedArrayObtainStyledAttributes.getResourceId(n.FlippableView_front_layout, -1);
            this.backLayoutId = typedArrayObtainStyledAttributes.getResourceId(n.FlippableView_back_layout, -1);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void f() {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.views.flipcard.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.h(view);
            }
        };
        this.frontView.getRotationView().setOnClickListener(onClickListener);
        this.backView.getRotationView().setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view, e.a aVar) {
        if (this.listener != null) {
            if (this.frontView.getView().getVisibility() == 0) {
                this.listener.onFrontCardFlipped();
            } else {
                this.listener.onBackCardFlipped();
            }
        }
    }

    private void j() {
        d80.a aVar = this.frontView;
        if (aVar == null || this.backView == null) {
            return;
        }
        new e(this.flippedViewVisibilityNotifier).a(0.0f, aVar.getView().getVisibility() == 0 ? 90.0f : -90.0f, this);
    }

    public void c(d80.a aVar, d80.a aVar2) {
        this.frontView = aVar;
        this.backView = aVar2;
        removeAllViews();
        this.frontView.getView().setVisibility(0);
        addView(aVar.getView());
        this.backView.getView().setVisibility(8);
        addView(aVar2.getView());
        f();
    }

    public boolean g(View view) {
        return view instanceof d80.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View viewFindViewById = findViewById(g.flippable_front_card);
        View viewFindViewById2 = findViewById(g.flippable_back_card);
        if (g(viewFindViewById) && g(viewFindViewById2)) {
            this.frontView = (d80.a) viewFindViewById;
            this.backView = (d80.a) viewFindViewById2;
            f();
        }
    }

    public void setRotationListener(a aVar) {
        this.listener = aVar;
    }

    public FlippableView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.flippedViewVisibilityNotifier = new e.c() { // from class: com.disney.wdpro.support.views.flipcard.a
            @Override // com.disney.wdpro.support.util.animation.e.c
            public final void a(View view, e.a aVar) {
                this.a.i(view, aVar);
            }
        };
        e(context, attributeSet);
        d();
    }
}
