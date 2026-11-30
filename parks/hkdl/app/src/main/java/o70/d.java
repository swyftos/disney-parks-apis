package o70;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.k0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class d extends k0 {
    private List<Fragment> fragmentList;
    private List<String> titleList;

    public d(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.fragmentList = new ArrayList();
        this.titleList = new ArrayList();
    }

    public int c() {
        return this.fragmentList.size();
    }

    public CharSequence e(int i) {
        return this.titleList.get(i);
    }

    public Fragment p(int i) {
        return this.fragmentList.get(i);
    }

    public void q(Fragment fragment, String str) {
        this.fragmentList.add(fragment);
        this.titleList.add(str);
    }
}
