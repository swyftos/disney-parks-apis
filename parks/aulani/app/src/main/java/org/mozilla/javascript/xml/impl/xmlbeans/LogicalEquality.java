package org.mozilla.javascript.xml.impl.xmlbeans;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import org.apache.xmlbeans.XmlCursor;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class LogicalEquality {
    public static boolean nodesEqual(XmlCursor xmlCursor, XmlCursor xmlCursor2) {
        if (xmlCursor.isStartdoc()) {
            xmlCursor.toFirstContentToken();
        }
        if (xmlCursor2.isStartdoc()) {
            xmlCursor2.toFirstContentToken();
        }
        if (xmlCursor.currentTokenType() != xmlCursor2.currentTokenType()) {
            return false;
        }
        if (xmlCursor.isEnddoc()) {
            return true;
        }
        if (xmlCursor.isAttr()) {
            return attributesEqual(xmlCursor, xmlCursor2);
        }
        if (xmlCursor.isText()) {
            return textNodesEqual(xmlCursor, xmlCursor2);
        }
        if (xmlCursor.isComment()) {
            return commentsEqual(xmlCursor, xmlCursor2);
        }
        if (xmlCursor.isProcinst()) {
            return processingInstructionsEqual(xmlCursor, xmlCursor2);
        }
        if (xmlCursor.isStart()) {
            return elementsEqual(xmlCursor, xmlCursor2);
        }
        return false;
    }

    private static boolean elementsEqual(XmlCursor xmlCursor, XmlCursor xmlCursor2) {
        if (!qnamesEqual(xmlCursor.getName(), xmlCursor2.getName())) {
            return false;
        }
        nextToken(xmlCursor);
        nextToken(xmlCursor2);
        boolean zElementsEqual = true;
        while (xmlCursor.currentTokenType() == xmlCursor2.currentTokenType()) {
            if (xmlCursor.isEnd() || xmlCursor.isEnddoc()) {
                return zElementsEqual;
            }
            if (xmlCursor.isAttr()) {
                zElementsEqual = attributeListsEqual(xmlCursor, xmlCursor2);
            } else {
                if (xmlCursor.isText()) {
                    zElementsEqual = textNodesEqual(xmlCursor, xmlCursor2);
                } else if (xmlCursor.isComment()) {
                    zElementsEqual = commentsEqual(xmlCursor, xmlCursor2);
                } else if (xmlCursor.isProcinst()) {
                    zElementsEqual = processingInstructionsEqual(xmlCursor, xmlCursor2);
                } else if (xmlCursor.isStart()) {
                    zElementsEqual = elementsEqual(xmlCursor, xmlCursor2);
                }
                nextToken(xmlCursor);
                nextToken(xmlCursor2);
            }
            if (!zElementsEqual) {
                return zElementsEqual;
            }
        }
        return false;
    }

    private static boolean attributeListsEqual(XmlCursor xmlCursor, XmlCursor xmlCursor2) {
        TreeMap treeMapLoadAttributeMap = loadAttributeMap(xmlCursor);
        TreeMap treeMapLoadAttributeMap2 = loadAttributeMap(xmlCursor2);
        if (treeMapLoadAttributeMap.size() != treeMapLoadAttributeMap2.size()) {
            return false;
        }
        Set setKeySet = treeMapLoadAttributeMap.keySet();
        Set setKeySet2 = treeMapLoadAttributeMap2.keySet();
        Iterator it = setKeySet.iterator();
        Iterator it2 = setKeySet2.iterator();
        boolean z = true;
        while (z && it.hasNext()) {
            String str = (String) it.next();
            String str2 = (String) it2.next();
            if (!str.equals(str2) || !qnamesEqual((javax.xml.namespace.QName) treeMapLoadAttributeMap.get(str), (javax.xml.namespace.QName) treeMapLoadAttributeMap2.get(str2))) {
                z = false;
            }
        }
        return z;
    }

    private static TreeMap loadAttributeMap(XmlCursor xmlCursor) {
        TreeMap treeMap = new TreeMap();
        while (xmlCursor.isAttr()) {
            treeMap.put(xmlCursor.getTextValue(), xmlCursor.getName());
            nextToken(xmlCursor);
        }
        return treeMap;
    }

    private static boolean attributesEqual(XmlCursor xmlCursor, XmlCursor xmlCursor2) {
        return xmlCursor.isAttr() && xmlCursor2.isAttr() && qnamesEqual(xmlCursor.getName(), xmlCursor2.getName()) && xmlCursor.getTextValue().equals(xmlCursor2.getTextValue());
    }

    private static boolean textNodesEqual(XmlCursor xmlCursor, XmlCursor xmlCursor2) {
        return xmlCursor.isText() && xmlCursor2.isText() && xmlCursor.getChars().equals(xmlCursor2.getChars());
    }

    private static boolean commentsEqual(XmlCursor xmlCursor, XmlCursor xmlCursor2) {
        return xmlCursor.isComment() && xmlCursor2.isComment() && xmlCursor.getTextValue().equals(xmlCursor2.getTextValue());
    }

    private static boolean processingInstructionsEqual(XmlCursor xmlCursor, XmlCursor xmlCursor2) {
        return xmlCursor.isProcinst() && xmlCursor2.isProcinst() && qnamesEqual(xmlCursor.getName(), xmlCursor2.getName()) && xmlCursor.getTextValue().equals(xmlCursor2.getTextValue());
    }

    private static boolean qnamesEqual(javax.xml.namespace.QName qName, javax.xml.namespace.QName qName2) {
        return qName.getNamespaceURI().equals(qName2.getNamespaceURI()) && qName.getLocalPart().equals(qName2.getLocalPart());
    }

    private static void nextToken(XmlCursor xmlCursor) {
        do {
            xmlCursor.toNextToken();
            if (!xmlCursor.isText()) {
                return;
            }
        } while (xmlCursor.getChars().trim().length() <= 0);
    }
}
