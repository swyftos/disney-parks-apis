package u4;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22229a;

    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k f22230a;

        a(k kVar) {
            this.f22230a = kVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
            j jVarB = this.f22230a.b(i6);
            if (jVarB == null) {
                return null;
            }
            return jVarB.f1();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i6) {
            List<j> listC = this.f22230a.c(str, i6);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList.add(listC.get(i7).f1());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i6) {
            j jVarD = this.f22230a.d(i6);
            if (jVarD == null) {
                return null;
            }
            return jVarD.f1();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i6, int i7, Bundle bundle) {
            return this.f22230a.f(i6, i7, bundle);
        }
    }

    static class b extends a {
        b(k kVar) {
            super(kVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i6, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f22230a.a(i6, j.g1(accessibilityNodeInfo), str, bundle);
        }
    }

    public k() {
        this.f22229a = new b(this);
    }

    public void a(int i6, j jVar, String str, Bundle bundle) {
    }

    public j b(int i6) {
        return null;
    }

    public List<j> c(String str, int i6) {
        return null;
    }

    public j d(int i6) {
        return null;
    }

    public Object e() {
        return this.f22229a;
    }

    public boolean f(int i6, int i7, Bundle bundle) {
        return false;
    }

    public k(Object obj) {
        this.f22229a = obj;
    }
}
