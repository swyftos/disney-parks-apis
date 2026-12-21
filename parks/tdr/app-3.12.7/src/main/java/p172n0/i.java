package p172n0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f48727a;

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i f48728a;

        a(i iVar) {
            this.f48728a = iVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            h hVarB = this.f48728a.b(i10);
            if (hVarB == null) {
                return null;
            }
            return hVarB.E0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<h> listC = this.f48728a.c(str, i10);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(listC.get(i11).E0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            h hVarD = this.f48728a.d(i10);
            if (hVarD == null) {
                return null;
            }
            return hVarD.E0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f48728a.f(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    static class b extends a {
        b(i iVar) {
            super(iVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f48728a.a(i10, h.F0(accessibilityNodeInfo), str, bundle);
        }
    }

    public i() {
        this.f48727a = new b(this);
    }

    public h b(int i10) {
        return null;
    }

    public List<h> c(String str, int i10) {
        return null;
    }

    public h d(int i10) {
        return null;
    }

    public Object e() {
        return this.f48727a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public i(Object obj) {
        this.f48727a = obj;
    }

    public void a(int i10, h hVar, String str, Bundle bundle) {
    }
}
