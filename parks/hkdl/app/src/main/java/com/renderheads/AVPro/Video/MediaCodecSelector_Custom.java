package com.renderheads.AVPro.Video;

import java.util.ArrayList;
import java.util.List;
import q6.a0;
import q6.p;
import q6.v;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class MediaCodecSelector_Custom implements v {
    private boolean m_PreferSoftware;

    public MediaCodecSelector_Custom(boolean z) {
        this.m_PreferSoftware = z;
    }

    public boolean IsSoftwareCodec(String str) {
        if (str.toLowerCase().startsWith("omx.google.") || str.toLowerCase().startsWith("c2.android.")) {
            return true;
        }
        return (str.toLowerCase().startsWith("omx.") || str.toLowerCase().startsWith("c2.")) ? false : true;
    }

    public List<p> getDecoderInfos(String str, boolean z, boolean z2) {
        if (!str.contains("video") || !this.m_PreferSoftware) {
            return v.a.getDecoderInfos(str, z, z2);
        }
        List listK = a0.k(str, z, z2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listK.size(); i++) {
            if (IsSoftwareCodec(((p) listK.get(i)).a)) {
                AVPLog.Error("IsSoftwareCodec TRUE = " + ((p) listK.get(i)).a.toLowerCase(), new Object[0]);
                arrayList.add((p) listK.get(i));
            }
        }
        return arrayList;
    }
}
