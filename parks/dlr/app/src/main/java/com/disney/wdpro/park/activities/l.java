package com.disney.wdpro.park.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/park/activities/l;", "Lcom/disney/wdpro/commons/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends com.disney.wdpro.commons.d {
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Y(l lVar, View view) {
        com.disney.wdpro.support.util.u.b(lVar);
        String string = ((EditText) lVar.findViewById(w6.txt_deeplink)).getText().toString();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) lVar).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        o0.e(cVar, lVar, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(y6.activity_deeplink_launcher);
        TextView textView = (TextView) findViewById(w6.tv_deeplink_schema);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s://", Arrays.copyOf(new Object[]{getString(a7.deeplink_schema)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        findViewById(w6.launch_button).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.Y(this.a, view);
            }
        });
    }
}
