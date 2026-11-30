package os;

import android.content.Context;
import javax.inject.Inject;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class r extends a<cu.p> {
    @Inject
    public r(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a.C0109a c0109a, cu.p pVar) {
        int iB = pVar.b();
        int iA = pVar.a();
        c0109a.messageTitle.setText(iB);
        if (iA == n2.cb_empty_string) {
            c0109a.messageSubtitle.setVisibility(8);
        } else {
            c0109a.messageSubtitle.setText(iA);
            c0109a.messageSubtitle.setVisibility(0);
        }
    }
}
