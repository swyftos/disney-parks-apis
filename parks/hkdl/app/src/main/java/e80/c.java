package e80;

import com.google.common.collect.u0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class c implements r {
    private static final long serialVersionUID = 1;
    private final d category;
    private final List<s> filterItems;
    private final String groupTitle;
    private final List<String> visibleSubCategories;

    public c(String str, d dVar, List<s> list) {
        this(str, dVar, list, u0.h());
    }

    @Override // e80.r
    public List<s> W1() {
        return this.filterItems;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        return f0().equals(((c) obj).f0());
    }

    @Override // e80.r
    public d f0() {
        return this.category;
    }

    @Override // e80.r
    public List<String> f1() {
        return this.visibleSubCategories;
    }

    public int hashCode() {
        return (f0() != null ? f0().hashCode() : 0) * 31;
    }

    @Override // e80.r
    public String w1() {
        return this.groupTitle;
    }

    public c(String str, d dVar, List<s> list, List<String> list2) {
        this.groupTitle = str;
        this.category = dVar;
        this.filterItems = list;
        this.visibleSubCategories = list2;
    }
}
