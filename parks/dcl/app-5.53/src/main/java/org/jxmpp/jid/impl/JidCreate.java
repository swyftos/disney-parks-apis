package org.jxmpp.jid.impl;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.jxmpp.JxmppContext;
import org.jxmpp.jid.BareJid;
import org.jxmpp.jid.DomainBareJid;
import org.jxmpp.jid.DomainFullJid;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityFullJid;
import org.jxmpp.jid.EntityJid;
import org.jxmpp.jid.FullJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.parts.Domainpart;
import org.jxmpp.jid.parts.Localpart;
import org.jxmpp.jid.parts.Resourcepart;
import org.jxmpp.stringprep.XmppStringprepException;
import org.jxmpp.util.XmppStringUtils;
import org.jxmpp.util.cache.Cache;
import org.jxmpp.util.cache.LruCache;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JidCreate {
    private static final Cache<String, Jid> JID_CACHE = new LruCache(100);
    private static final Cache<String, BareJid> BAREJID_CACHE = new LruCache(100);
    private static final Cache<String, EntityJid> ENTITYJID_CACHE = new LruCache(100);
    private static final Cache<String, FullJid> FULLJID_CACHE = new LruCache(100);
    private static final Cache<String, EntityBareJid> ENTITY_BAREJID_CACHE = new LruCache(100);
    private static final Cache<String, EntityFullJid> ENTITY_FULLJID_CACHE = new LruCache(100);
    private static final Cache<String, DomainBareJid> DOMAINJID_CACHE = new LruCache(100);
    private static final Cache<String, DomainFullJid> DOMAINRESOURCEJID_CACHE = new LruCache(100);

    public static Jid from(String str, String str2, String str3, JxmppContext jxmppContext) throws XmppStringprepException {
        Jid domainAndResourcepartJid;
        Jid jidLookup;
        if (str2.isEmpty()) {
            throw XmppStringprepException.MissingDomainpart.from(str, str3);
        }
        String strCompleteJidFrom = XmppStringUtils.completeJidFrom(str, str2, str3);
        if (jxmppContext.isCachingEnabled() && (jidLookup = JID_CACHE.lookup(strCompleteJidFrom)) != null) {
            return jidLookup;
        }
        if (str != null && str3 != null) {
            domainAndResourcepartJid = new LocalDomainAndResourcepartJid(str, str2, str3, jxmppContext);
        } else if (str != null && str3 == null) {
            domainAndResourcepartJid = new LocalAndDomainpartJid(str, str2, jxmppContext);
        } else if (str == null && str3 == null) {
            domainAndResourcepartJid = new DomainpartJid(str2, jxmppContext);
        } else {
            domainAndResourcepartJid = (str != null || str3 == null) ? null : new DomainAndResourcepartJid(str2, str3, jxmppContext);
        }
        if (jxmppContext.isCachingEnabled()) {
            JID_CACHE.put(strCompleteJidFrom, domainAndResourcepartJid);
        }
        return domainAndResourcepartJid;
    }

    public static Jid from(CharSequence charSequence) throws XmppStringprepException {
        return from(charSequence.toString());
    }

    public static Jid from(String str) throws XmppStringprepException {
        return from(str, JxmppContext.getDefaultContext());
    }

    public static Jid from(String str, JxmppContext jxmppContext) throws XmppStringprepException {
        try {
            return from(XmppStringUtils.parseLocalpart(str), XmppStringUtils.parseDomain(str), XmppStringUtils.parseResource(str), jxmppContext);
        } catch (XmppStringprepException e) {
            throw new XmppStringprepException(str, e);
        }
    }

    public static BareJid bareFrom(String str) throws XmppStringprepException {
        return bareFrom(str, JxmppContext.getDefaultContext());
    }

    public static BareJid bareFrom(String str, JxmppContext jxmppContext) throws XmppStringprepException {
        BareJid localAndDomainpartJid;
        BareJid bareJidLookup;
        if (jxmppContext.isCachingEnabled() && (bareJidLookup = BAREJID_CACHE.lookup(str)) != null) {
            return bareJidLookup;
        }
        String localpart = XmppStringUtils.parseLocalpart(str);
        String domain = XmppStringUtils.parseDomain(str);
        if (localpart != null) {
            try {
                if (localpart.length() == 0) {
                    localAndDomainpartJid = new DomainpartJid(domain, jxmppContext);
                } else {
                    localAndDomainpartJid = new LocalAndDomainpartJid(localpart, domain, jxmppContext);
                }
            } catch (XmppStringprepException e) {
                throw new XmppStringprepException(str, e);
            }
        } else {
            localAndDomainpartJid = new DomainpartJid(domain, jxmppContext);
        }
        if (jxmppContext.isCachingEnabled()) {
            BAREJID_CACHE.put(str, localAndDomainpartJid);
        }
        return localAndDomainpartJid;
    }

    public static BareJid bareFromUrlEncoded(CharSequence charSequence) throws XmppStringprepException {
        return bareFrom(urlDecode(charSequence.toString()));
    }

    public static FullJid fullFrom(BareJid bareJid, Resourcepart resourcepart) {
        if (bareJid.isEntityBareJid()) {
            return new LocalDomainAndResourcepartJid((EntityBareJid) bareJid, resourcepart);
        }
        return new DomainAndResourcepartJid((DomainBareJid) bareJid, resourcepart);
    }

    public static EntityJid entityFrom(String str) throws XmppStringprepException {
        return entityFrom(str, false);
    }

    private static EntityJid entityFrom(String str, boolean z) throws XmppStringprepException {
        Localpart localpartFrom;
        EntityJid entityJidEntityFullFrom;
        Cache<String, EntityJid> cache = ENTITYJID_CACHE;
        EntityJid entityJidLookup = cache.lookup(str);
        if (entityJidLookup != null) {
            return entityJidLookup;
        }
        String localpart = XmppStringUtils.parseLocalpart(str);
        if (localpart == null) {
            throw new XmppStringprepException("Does not contain a localpart", str);
        }
        try {
            if (z) {
                localpartFrom = Localpart.fromUnescaped(localpart);
            } else {
                localpartFrom = Localpart.from(localpart);
            }
            try {
                Domainpart domainpartFrom = Domainpart.from(XmppStringUtils.parseDomain(str));
                String resource = XmppStringUtils.parseResource(str);
                if (resource != null) {
                    try {
                        entityJidEntityFullFrom = entityFullFrom(localpartFrom, domainpartFrom, Resourcepart.from(resource));
                    } catch (XmppStringprepException e) {
                        throw new XmppStringprepException(str, e);
                    }
                } else {
                    entityJidEntityFullFrom = entityBareFrom(localpartFrom, domainpartFrom);
                }
                cache.put(str, entityJidEntityFullFrom);
                return entityJidEntityFullFrom;
            } catch (XmppStringprepException e2) {
                throw new XmppStringprepException(str, e2);
            }
        } catch (XmppStringprepException e3) {
            throw new XmppStringprepException(str, e3);
        }
    }

    public static EntityBareJid entityBareFrom(CharSequence charSequence) throws XmppStringprepException {
        return entityBareFrom(charSequence.toString());
    }

    public static EntityBareJid entityBareFrom(String str) throws XmppStringprepException {
        return entityBareFrom(str, JxmppContext.getDefaultContext());
    }

    public static EntityBareJid entityBareFrom(String str, JxmppContext jxmppContext) throws XmppStringprepException {
        EntityBareJid entityBareJidLookup;
        if (jxmppContext.isCachingEnabled() && (entityBareJidLookup = ENTITY_BAREJID_CACHE.lookup(str)) != null) {
            return entityBareJidLookup;
        }
        try {
            LocalAndDomainpartJid localAndDomainpartJid = new LocalAndDomainpartJid(XmppStringUtils.parseLocalpart(str), XmppStringUtils.parseDomain(str), jxmppContext);
            if (jxmppContext.isCachingEnabled()) {
                ENTITY_BAREJID_CACHE.put(str, localAndDomainpartJid);
            }
            return localAndDomainpartJid;
        } catch (XmppStringprepException e) {
            throw new XmppStringprepException(str, e);
        }
    }

    public static EntityBareJid entityBareFrom(Localpart localpart, Domainpart domainpart) {
        return new LocalAndDomainpartJid(localpart, domainpart);
    }

    public static EntityFullJid entityFullFrom(String str) throws XmppStringprepException {
        Cache<String, EntityFullJid> cache = ENTITY_FULLJID_CACHE;
        EntityFullJid entityFullJidLookup = cache.lookup(str);
        if (entityFullJidLookup != null) {
            return entityFullJidLookup;
        }
        try {
            EntityFullJid entityFullJidEntityFullFrom = entityFullFrom(XmppStringUtils.parseLocalpart(str), XmppStringUtils.parseDomain(str), XmppStringUtils.parseResource(str));
            cache.put(str, entityFullJidEntityFullFrom);
            return entityFullJidEntityFullFrom;
        } catch (XmppStringprepException e) {
            throw new XmppStringprepException(str, e);
        }
    }

    public static EntityFullJid entityFullFrom(String str, String str2, String str3) throws XmppStringprepException {
        return entityFullFrom(str, str2, str3, JxmppContext.getDefaultContext());
    }

    public static EntityFullJid entityFullFrom(String str, String str2, String str3, JxmppContext jxmppContext) throws XmppStringprepException {
        try {
            return new LocalDomainAndResourcepartJid(str, str2, str3, jxmppContext);
        } catch (XmppStringprepException e) {
            throw new XmppStringprepException(str + '@' + str2 + '/' + str3, e);
        }
    }

    public static EntityFullJid entityFullFrom(Localpart localpart, Domainpart domainpart, Resourcepart resourcepart) {
        return entityFullFrom(entityBareFrom(localpart, domainpart), resourcepart);
    }

    public static EntityFullJid entityFullFrom(EntityBareJid entityBareJid, Resourcepart resourcepart) {
        return new LocalDomainAndResourcepartJid(entityBareJid, resourcepart);
    }

    public static DomainBareJid domainBareFrom(String str) throws XmppStringprepException {
        return domainBareFrom(str, JxmppContext.getDefaultContext());
    }

    public static DomainBareJid domainBareFrom(String str, JxmppContext jxmppContext) throws XmppStringprepException {
        DomainBareJid domainBareJidLookup;
        if (jxmppContext.isCachingEnabled() && (domainBareJidLookup = DOMAINJID_CACHE.lookup(str)) != null) {
            return domainBareJidLookup;
        }
        try {
            DomainpartJid domainpartJid = new DomainpartJid(XmppStringUtils.parseDomain(str), jxmppContext);
            if (jxmppContext.isCachingEnabled()) {
                DOMAINJID_CACHE.put(str, domainpartJid);
            }
            return domainpartJid;
        } catch (XmppStringprepException e) {
            throw new XmppStringprepException(str, e);
        }
    }

    private static String urlDecode(CharSequence charSequence) {
        try {
            return URLDecoder.decode(charSequence.toString(), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
