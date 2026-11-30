package org.mozilla.javascript.xml.impl.xmlbeans;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.XmlCursor;
import org.mozilla.javascript.ObjArray;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
class NamespaceHelper {
    private XMLLibImpl lib;
    private final Map prefixToURI;
    private final Set undeclared;
    private final Map uriToPrefix;

    private NamespaceHelper(XMLLibImpl xMLLibImpl) {
        HashMap map = new HashMap();
        this.prefixToURI = map;
        HashMap map2 = new HashMap();
        this.uriToPrefix = map2;
        this.undeclared = new HashSet();
        this.lib = xMLLibImpl;
        map.put("", "");
        HashSet hashSet = new HashSet();
        hashSet.add("");
        map2.put("", hashSet);
    }

    private void declareNamespace(String str, String str2, ObjArray objArray) {
        Set hashSet = (Set) this.uriToPrefix.get(str2);
        if (hashSet == null) {
            hashSet = new HashSet();
            this.uriToPrefix.put(str2, hashSet);
        }
        if (hashSet.contains(str)) {
            return;
        }
        String str3 = (String) this.prefixToURI.get(str);
        hashSet.add(str);
        this.prefixToURI.put(str, str2);
        if (objArray != null) {
            objArray.add(new Namespace(this.lib, str, str2));
        }
        if (str3 != null) {
            ((Set) this.uriToPrefix.get(str3)).remove(str);
        }
    }

    private void processName(XmlCursor xmlCursor, ObjArray objArray) {
        String namespaceURI = xmlCursor.getName().getNamespaceURI();
        Set set = (Set) this.uriToPrefix.get(namespaceURI);
        if (set == null || set.size() == 0) {
            this.undeclared.add(namespaceURI);
            if (objArray != null) {
                objArray.add(new Namespace(this.lib, namespaceURI));
            }
        }
    }

    private void update(XmlCursor xmlCursor, ObjArray objArray) {
        xmlCursor.push();
        while (xmlCursor.toNextToken().isAnyAttr()) {
            if (xmlCursor.isNamespace()) {
                javax.xml.namespace.QName name = xmlCursor.getName();
                declareNamespace(name.getLocalPart(), name.getNamespaceURI(), objArray);
            }
        }
        xmlCursor.pop();
        processName(xmlCursor, objArray);
        xmlCursor.push();
        boolean firstAttribute = xmlCursor.toFirstAttribute();
        while (firstAttribute) {
            processName(xmlCursor, objArray);
            firstAttribute = xmlCursor.toNextAttribute();
        }
        xmlCursor.pop();
    }

    public static Object[] inScopeNamespaces(XMLLibImpl xMLLibImpl, XmlCursor xmlCursor) {
        ObjArray objArray = new ObjArray();
        NamespaceHelper namespaceHelper = new NamespaceHelper(xMLLibImpl);
        xmlCursor.push();
        int i = 0;
        while (xmlCursor.hasPrevToken()) {
            if (xmlCursor.isContainer()) {
                xmlCursor.push();
                i++;
            }
            xmlCursor.toParent();
        }
        for (int i2 = 0; i2 < i; i2++) {
            xmlCursor.pop();
            namespaceHelper.update(xmlCursor, null);
        }
        for (Map.Entry entry : namespaceHelper.prefixToURI.entrySet()) {
            objArray.add(new Namespace(xMLLibImpl, (String) entry.getKey(), (String) entry.getValue()));
        }
        Iterator it = namespaceHelper.undeclared.iterator();
        while (it.hasNext()) {
            objArray.add(new Namespace(xMLLibImpl, (String) it.next()));
        }
        xmlCursor.pop();
        return objArray.toArray();
    }

    static Namespace getNamespace(XMLLibImpl xMLLibImpl, XmlCursor xmlCursor, Object[] objArr) {
        String namespaceURI;
        String prefix;
        if (xmlCursor.isProcinst()) {
            prefix = "";
            namespaceURI = "";
        } else {
            javax.xml.namespace.QName name = xmlCursor.getName();
            namespaceURI = name.getNamespaceURI();
            prefix = name.getPrefix();
        }
        if (objArr == null) {
            return new Namespace(xMLLibImpl, prefix, namespaceURI);
        }
        Namespace namespace = null;
        for (int i = 0; i != objArr.length; i++) {
            Namespace namespace2 = (Namespace) objArr[i];
            if (namespace2 != null && namespace2.uri().equals(namespaceURI)) {
                if (prefix.equals(namespace2.prefix())) {
                    namespace = namespace2;
                    break;
                }
                if (namespace == null || (namespace.prefix() == null && namespace2.prefix() != null)) {
                    namespace = namespace2;
                }
            }
        }
        return namespace == null ? new Namespace(xMLLibImpl, prefix, namespaceURI) : namespace;
    }

    public static Object[] namespaceDeclarations(XMLLibImpl xMLLibImpl, XmlCursor xmlCursor) {
        ObjArray objArray = new ObjArray();
        NamespaceHelper namespaceHelper = new NamespaceHelper(xMLLibImpl);
        xmlCursor.push();
        int i = 0;
        while (xmlCursor.hasPrevToken()) {
            if (xmlCursor.isContainer()) {
                xmlCursor.push();
                i++;
            }
            xmlCursor.toParent();
        }
        for (int i2 = 0; i2 < i - 1; i2++) {
            xmlCursor.pop();
            namespaceHelper.update(xmlCursor, null);
        }
        if (i > 0) {
            xmlCursor.pop();
            namespaceHelper.update(xmlCursor, objArray);
        }
        xmlCursor.pop();
        return objArray.toArray();
    }

    public static Map getAllNamespaces(XMLLibImpl xMLLibImpl, XmlCursor xmlCursor) {
        NamespaceHelper namespaceHelper = new NamespaceHelper(xMLLibImpl);
        xmlCursor.push();
        int i = 0;
        while (xmlCursor.hasPrevToken()) {
            if (xmlCursor.isContainer()) {
                xmlCursor.push();
                i++;
            }
            xmlCursor.toParent();
        }
        for (int i2 = 0; i2 < i; i2++) {
            xmlCursor.pop();
            namespaceHelper.update(xmlCursor, null);
        }
        xmlCursor.pop();
        return namespaceHelper.prefixToURI;
    }

    public static void getNamespaces(XmlCursor xmlCursor, Map map) {
        xmlCursor.push();
        while (xmlCursor.toNextToken().isAnyAttr()) {
            if (xmlCursor.isNamespace()) {
                javax.xml.namespace.QName name = xmlCursor.getName();
                map.put(name.getLocalPart(), name.getNamespaceURI());
            }
        }
        xmlCursor.pop();
    }

    public static void removeNamespace(XmlCursor xmlCursor, String str) {
        xmlCursor.push();
        while (xmlCursor.toNextToken().isAnyAttr()) {
            if (xmlCursor.isNamespace() && xmlCursor.getName().getLocalPart().equals(str)) {
                xmlCursor.removeXml();
                break;
            }
        }
        xmlCursor.pop();
    }
}
