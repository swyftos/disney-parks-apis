package p071o0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19133a;

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i f19134a;

        a(i iVar) {
            this.f19134a = iVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i5) {
            h hVarB = this.f19134a.b(i5);
            if (hVarB == null) {
                return null;
            }
            return hVarB.E0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i5) {
            List<h> listC = this.f19134a.c(str, i5);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(listC.get(i6).E0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i5) {
            h hVarD = this.f19134a.d(i5);
            if (hVarD == null) {
                return null;
            }
            return hVarD.E0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i5, int i6, Bundle bundle) {
            return this.f19134a.f(i5, i6, bundle);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    static class b extends a {
        b(i iVar) {
            super(iVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i5, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f19134a.a(i5, h.F0(accessibilityNodeInfo), str, bundle);
        }
    }

    public i() {
        this.f19133a = new b(this);
    }

    public h b(int i5) {
        return null;
    }

    public List<h> c(String str, int i5) {
        return null;
    }

    public h d(int i5) {
        return null;
    }

    public Object e() {
        return this.f19133a;
    }

    public boolean f(int i5, int i6, Bundle bundle) {
        return false;
    }

    public i(Object obj) {
        this.f19133a = obj;
    }

    public void a(int i5, h hVar, String str, Bundle bundle) {
    }
}
