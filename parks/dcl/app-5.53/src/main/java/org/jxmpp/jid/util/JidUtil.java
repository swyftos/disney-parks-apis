package org.jxmpp.jid.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JidUtil {
    public static void filterEntityBareJid(Collection<? extends Jid> collection, Collection<? super EntityBareJid> collection2) {
        Iterator<? extends Jid> it = collection.iterator();
        while (it.hasNext()) {
            EntityBareJid entityBareJidAsEntityBareJidIfPossible = it.next().asEntityBareJidIfPossible();
            if (entityBareJidAsEntityBareJidIfPossible != null) {
                collection2.add(entityBareJidAsEntityBareJidIfPossible);
            }
        }
    }

    public static List<EntityBareJid> filterEntityBareJidList(Collection<? extends Jid> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        filterEntityBareJid(collection, arrayList);
        return arrayList;
    }

    public static Set<Jid> jidSetFrom(Collection<? extends CharSequence> collection) {
        HashSet hashSet = new HashSet(collection.size());
        jidsFrom(collection, hashSet, null);
        return hashSet;
    }

    public static void jidsFrom(Collection<? extends CharSequence> collection, Collection<? super Jid> collection2, List<XmppStringprepException> list) {
        Iterator<? extends CharSequence> it = collection.iterator();
        while (it.hasNext()) {
            try {
                collection2.add(JidCreate.from(it.next()));
            } catch (XmppStringprepException e) {
                if (list != null) {
                    list.add(e);
                } else {
                    throw new AssertionError(e);
                }
            }
        }
    }

    public static List<String> toStringList(Collection<? extends Jid> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        toStrings(collection, arrayList);
        return arrayList;
    }

    public static void toStrings(Collection<? extends Jid> collection, Collection<? super String> collection2) {
        Iterator<? extends Jid> it = collection.iterator();
        while (it.hasNext()) {
            collection2.add(it.next().toString());
        }
    }

    public static boolean equals(Jid jid, Jid jid2) {
        if (jid != null) {
            return jid.equals((CharSequence) jid2);
        }
        return jid2 == null;
    }
}
