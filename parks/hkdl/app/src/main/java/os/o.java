package os;

import android.content.Context;
import android.text.TextUtils;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class o extends a<cu.i> {
    @Inject
    public o(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a.C0109a c0109a, cu.i iVar) {
        String strA = bp.m.a(this.context.getString(iVar.b()));
        String strA2 = bp.m.a(this.context.getString(iVar.a()));
        c0109a.messageTitle.setText(strA);
        if (TextUtils.isEmpty(strA2)) {
            c0109a.messageSubtitle.setVisibility(8);
        } else {
            c0109a.messageSubtitle.setText(strA2);
            c0109a.messageSubtitle.setVisibility(0);
        }
    }
}
