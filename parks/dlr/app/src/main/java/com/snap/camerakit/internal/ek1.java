package com.snap.camerakit.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/internal/ek1;", "Landroid/view/View;", "Lcom/snap/camerakit/internal/fk0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", Utils.Str.EMPTY_STRING, "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class ek1 extends View implements fk0 {
    public boolean a;
    public boolean b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ek1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        vc0.j(context, "context");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
    public static final boolean b(ek1 ek1Var, ha0 ha0Var, View view, MotionEvent motionEvent) {
        vc0.j(ek1Var, "this$0");
        vc0.j(ha0Var, "$model");
        if (motionEvent.getActionMasked() == 0) {
            ek1Var.b = true;
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            ek1Var.b = false;
        }
        ?? r2 = ((b00) ha0Var).a;
        vc0.i(view, "v");
        return ((Boolean) r2.a(view, motionEvent)).booleanValue();
    }

    @Override // com.snap.camerakit.internal.mo2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(final ha0 ha0Var) {
        vc0.j(ha0Var, "model");
        if (ha0Var instanceof mp) {
            if (this.b) {
                this.a = true;
                return;
            } else {
                setOnTouchListener(null);
                setEnabled(false);
                return;
            }
        }
        if (ha0Var instanceof b00) {
            setOnTouchListener(new View.OnTouchListener() { // from class: com.snap.camerakit.internal.n90
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return ek1.b(this.a, ha0Var, view, motionEvent);
                }
            });
            this.a = false;
            setEnabled(true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vc0.j(motionEvent, "event");
        if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && this.a) {
            setOnTouchListener(null);
            this.b = false;
            setEnabled(false);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        vc0.j(context, "context");
    }
}
