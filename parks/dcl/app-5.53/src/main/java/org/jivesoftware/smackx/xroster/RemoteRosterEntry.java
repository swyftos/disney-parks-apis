package org.jivesoftware.smackx.xroster;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RemoteRosterEntry {
    private final List<String> groupNames;
    private final String name;
    private final Jid user;

    public RemoteRosterEntry(Jid jid, String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        this.groupNames = arrayList;
        this.user = jid;
        this.name = str;
        if (strArr != null) {
            arrayList.addAll(Arrays.asList(strArr));
        }
    }

    public Jid getUser() {
        return this.user;
    }

    public String getName() {
        return this.name;
    }

    public Iterator<String> getGroupNames() {
        Iterator<String> it;
        synchronized (this.groupNames) {
            it = Collections.unmodifiableList(this.groupNames).iterator();
        }
        return it;
    }

    public String[] getGroupArrayNames() {
        String[] strArr;
        synchronized (this.groupNames) {
            strArr = (String[]) Collections.unmodifiableList(this.groupNames).toArray(new String[this.groupNames.size()]);
        }
        return strArr;
    }

    public String toXML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<item jid=\"");
        sb.append((CharSequence) this.user);
        sb.append('\"');
        if (this.name != null) {
            sb.append(" name=\"");
            sb.append(this.name);
            sb.append('\"');
        }
        sb.append(Typography.greater);
        synchronized (this.groupNames) {
            try {
                for (String str : this.groupNames) {
                    sb.append("<group>");
                    sb.append(str);
                    sb.append("</group>");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append("</item>");
        return sb.toString();
    }
}
