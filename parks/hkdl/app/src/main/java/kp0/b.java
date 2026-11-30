package kp0;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b {
    private LinkedList a;
    private d b = new d(null);
    private e c = null;
    private int d = 0;

    private List a(a aVar) {
        List listB;
        return (aVar == null || (listB = aVar.b()) == null) ? new jp0.a() : listB;
    }

    private Map b(a aVar) {
        Map mapA;
        return (aVar == null || (mapA = aVar.a()) == null) ? new jp0.c() : mapA;
    }

    private void d() throws c, IOException {
        e eVarD = this.b.d();
        this.c = eVarD;
        if (eVarD == null) {
            this.c = new e(-1, null);
        }
    }

    private int h(LinkedList linkedList) {
        if (linkedList.size() == 0) {
            return -1;
        }
        return ((Integer) linkedList.getFirst()).intValue();
    }

    public int c() {
        return this.b.a();
    }

    public Object e(Reader reader) throws c, IOException {
        return f(reader, null);
    }

    public Object f(Reader reader, a aVar) throws c, IOException {
        j(reader);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        do {
            d();
            int i = this.d;
            if (i == -1) {
                throw new c(c(), 1, this.c);
            }
            if (i == 0) {
                int i2 = this.c.a;
                if (i2 == 0) {
                    this.d = 1;
                    linkedList.addFirst(new Integer(1));
                    linkedList2.addFirst(this.c.b);
                } else if (i2 == 1) {
                    this.d = 2;
                    linkedList.addFirst(new Integer(2));
                    linkedList2.addFirst(b(aVar));
                } else if (i2 != 3) {
                    this.d = -1;
                } else {
                    this.d = 3;
                    linkedList.addFirst(new Integer(3));
                    linkedList2.addFirst(a(aVar));
                }
            } else {
                if (i == 1) {
                    if (this.c.a == -1) {
                        return linkedList2.removeFirst();
                    }
                    throw new c(c(), 1, this.c);
                }
                if (i == 2) {
                    e eVar = this.c;
                    int i3 = eVar.a;
                    if (i3 == 0) {
                        Object obj = eVar.b;
                        if (obj instanceof String) {
                            linkedList2.addFirst((String) obj);
                            this.d = 4;
                            linkedList.addFirst(new Integer(4));
                        } else {
                            this.d = -1;
                        }
                    } else if (i3 != 2) {
                        if (i3 != 5) {
                            this.d = -1;
                        }
                    } else if (linkedList2.size() > 1) {
                        linkedList.removeFirst();
                        linkedList2.removeFirst();
                        this.d = h(linkedList);
                    } else {
                        this.d = 1;
                    }
                } else if (i == 3) {
                    int i4 = this.c.a;
                    if (i4 == 0) {
                        ((List) linkedList2.getFirst()).add(this.c.b);
                    } else if (i4 == 1) {
                        List list = (List) linkedList2.getFirst();
                        Map mapB = b(aVar);
                        list.add(mapB);
                        this.d = 2;
                        linkedList.addFirst(new Integer(2));
                        linkedList2.addFirst(mapB);
                    } else if (i4 == 3) {
                        List list2 = (List) linkedList2.getFirst();
                        List listA = a(aVar);
                        list2.add(listA);
                        this.d = 3;
                        linkedList.addFirst(new Integer(3));
                        linkedList2.addFirst(listA);
                    } else if (i4 != 4) {
                        if (i4 != 5) {
                            this.d = -1;
                        }
                    } else if (linkedList2.size() > 1) {
                        linkedList.removeFirst();
                        linkedList2.removeFirst();
                        this.d = h(linkedList);
                    } else {
                        this.d = 1;
                    }
                } else if (i == 4) {
                    int i5 = this.c.a;
                    if (i5 == 0) {
                        linkedList.removeFirst();
                        ((Map) linkedList2.getFirst()).put((String) linkedList2.removeFirst(), this.c.b);
                        this.d = h(linkedList);
                    } else if (i5 == 1) {
                        linkedList.removeFirst();
                        String str = (String) linkedList2.removeFirst();
                        Map map = (Map) linkedList2.getFirst();
                        Map mapB2 = b(aVar);
                        map.put(str, mapB2);
                        this.d = 2;
                        linkedList.addFirst(new Integer(2));
                        linkedList2.addFirst(mapB2);
                    } else if (i5 == 3) {
                        linkedList.removeFirst();
                        String str2 = (String) linkedList2.removeFirst();
                        Map map2 = (Map) linkedList2.getFirst();
                        List listA2 = a(aVar);
                        map2.put(str2, listA2);
                        this.d = 3;
                        linkedList.addFirst(new Integer(3));
                        linkedList2.addFirst(listA2);
                    } else if (i5 != 6) {
                        this.d = -1;
                    }
                }
            }
            if (this.d == -1) {
                throw new c(c(), 1, this.c);
            }
        } while (this.c.a != -1);
        throw new c(c(), 1, this.c);
    }

    public Object g(String str, a aVar) throws c {
        try {
            return f(new StringReader(str), aVar);
        } catch (IOException e) {
            throw new c(-1, 2, e);
        }
    }

    public void i() {
        this.c = null;
        this.d = 0;
        this.a = null;
    }

    public void j(Reader reader) {
        this.b.e(reader);
        i();
    }
}
