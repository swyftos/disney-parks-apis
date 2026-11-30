package com.github.mustachejava.reflect.guards;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mustachejava.ObjectHandler;
import com.github.mustachejava.reflect.Guard;
import com.github.mustachejava.reflect.ReflectionObjectHandler;
import com.github.mustachejava.util.Wrapper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class WrappedGuard implements Guard {
    protected final int index;
    protected final ObjectHandler oh;
    private final List<Guard> wrapperGuard;
    protected final Wrapper[] wrappers;

    public WrappedGuard(ObjectHandler objectHandler, int i, List<Wrapper> list, List<Guard> list2) {
        this.oh = objectHandler;
        this.index = i;
        this.wrappers = (Wrapper[]) list.toArray(new Wrapper[list.size()]);
        this.wrapperGuard = list2;
    }

    @Override // com.github.mustachejava.reflect.Guard
    public boolean apply(Object[] objArr) {
        Object objUnwrap = ReflectionObjectHandler.unwrap(this.oh, this.index, this.wrappers, objArr);
        Iterator<Guard> it = this.wrapperGuard.iterator();
        while (it.hasNext()) {
            if (!it.next().apply(new Object[]{objUnwrap})) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "[WrappedGuard: " + this.index + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.wrapperGuard + "]";
    }
}
