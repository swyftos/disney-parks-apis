package com.microblink.blinkcard.activity;

import android.content.Intent;
import com.microblink.blinkcard.activity.edit.BlinkCardEditActivity;
import eg0.b;
import ye0.h;
import ze0.o;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class BlinkCardActivity extends a {
    private Intent f;

    @Override // com.microblink.blinkcard.activity.a
    protected final void X(Intent intent) {
        Intent intent2 = this.f;
        if (intent2 != null) {
            intent.putExtras(intent2);
        }
        ((b) this.b).t().h(intent);
        ((o) this.c).J().h(intent);
    }

    @Override // com.microblink.blinkcard.activity.a
    protected final b Y(Intent intent) {
        return new b(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microblink.blinkcard.activity.a
    protected final void b0(zf0.b bVar) {
        if (!((b) this.b).v()) {
            super.b0(bVar);
            return;
        }
        Intent intentX = BlinkCardEditActivity.X(this, ((b) this.b).q(), ((b) this.b).r(this), ((b) this.b).s(), ((b) this.b).h(), ((b) this.b).f());
        X(intentX);
        startActivityForResult(intentX, 235);
    }

    protected final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 235) {
            if (i2 == 99) {
                ((o) this.c).p();
            } else {
                this.f = intent;
                super.b0(zf0.b.SUCCESSFUL);
            }
        }
        super/*androidx.fragment.app.r*/.onActivityResult(i, i2, intent);
    }

    @Override // com.microblink.blinkcard.activity.a
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.microblink.blinkcard.activity.a, xe0.b.d
    public /* bridge */ /* synthetic */ h p() {
        return super.p();
    }
}
