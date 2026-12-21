package org.jivesoftware.smackx.muc.bookmarkautojoin;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jivesoftware.smack.ConnectionCreationListener;
import org.jivesoftware.smack.ConnectionListener;
import org.jivesoftware.smack.Manager;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPConnectionRegistry;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smackx.bookmarks.BookmarkManager;
import org.jivesoftware.smackx.bookmarks.BookmarkedConference;
import org.jivesoftware.smackx.muc.MultiUserChat;
import org.jivesoftware.smackx.muc.MultiUserChatException;
import org.jivesoftware.smackx.muc.MultiUserChatManager;
import org.jxmpp.jid.parts.Resourcepart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class MucBookmarkAutojoinManager extends Manager {
    private boolean autojoinEnabled;
    private final BookmarkManager bookmarkManager;
    private final MultiUserChatManager multiUserChatManager;
    private static final Logger LOGGER = Logger.getLogger(MucBookmarkAutojoinManager.class.getName());
    private static final Map<XMPPConnection, MucBookmarkAutojoinManager> INSTANCES = new WeakHashMap();
    private static boolean autojoinEnabledDefault = false;

    static {
        XMPPConnectionRegistry.addConnectionCreationListener(new ConnectionCreationListener() { // from class: org.jivesoftware.smackx.muc.bookmarkautojoin.MucBookmarkAutojoinManager.1
            @Override // org.jivesoftware.smack.ConnectionCreationListener
            public void connectionCreated(XMPPConnection xMPPConnection) {
                MucBookmarkAutojoinManager.getInstanceFor(xMPPConnection);
            }
        });
    }

    public static void setAutojoinPerDefault(boolean z) {
        autojoinEnabledDefault = z;
    }

    public static synchronized MucBookmarkAutojoinManager getInstanceFor(XMPPConnection xMPPConnection) {
        MucBookmarkAutojoinManager mucBookmarkAutojoinManager;
        Map<XMPPConnection, MucBookmarkAutojoinManager> map = INSTANCES;
        mucBookmarkAutojoinManager = map.get(xMPPConnection);
        if (mucBookmarkAutojoinManager == null) {
            mucBookmarkAutojoinManager = new MucBookmarkAutojoinManager(xMPPConnection);
            map.put(xMPPConnection, mucBookmarkAutojoinManager);
        }
        return mucBookmarkAutojoinManager;
    }

    private MucBookmarkAutojoinManager(XMPPConnection xMPPConnection) {
        super(xMPPConnection);
        this.autojoinEnabled = autojoinEnabledDefault;
        this.multiUserChatManager = MultiUserChatManager.getInstanceFor(xMPPConnection);
        this.bookmarkManager = BookmarkManager.getBookmarkManager(xMPPConnection);
        xMPPConnection.addConnectionListener(new ConnectionListener() { // from class: org.jivesoftware.smackx.muc.bookmarkautojoin.MucBookmarkAutojoinManager.2
            @Override // org.jivesoftware.smack.ConnectionListener
            public void authenticated(XMPPConnection xMPPConnection2, boolean z) {
                if (MucBookmarkAutojoinManager.this.autojoinEnabled) {
                    MucBookmarkAutojoinManager.this.autojoinBookmarkedConferences();
                }
            }
        });
    }

    public void setAutojoinEnabled(boolean z) {
        this.autojoinEnabled = z;
    }

    public void autojoinBookmarkedConferences() {
        try {
            List<BookmarkedConference> bookmarkedConferences = this.bookmarkManager.getBookmarkedConferences();
            Resourcepart resourcepart = connection().getUser().getResourcepart();
            for (BookmarkedConference bookmarkedConference : bookmarkedConferences) {
                if (bookmarkedConference.isAutoJoin()) {
                    Resourcepart nickname = bookmarkedConference.getNickname();
                    if (nickname == null) {
                        nickname = resourcepart;
                    }
                    try {
                        MultiUserChat.MucCreateConfigFormHandle mucCreateConfigFormHandleCreateOrJoinIfNecessary = this.multiUserChatManager.getMultiUserChat(bookmarkedConference.getJid()).createOrJoinIfNecessary(nickname, bookmarkedConference.getPassword());
                        if (mucCreateConfigFormHandleCreateOrJoinIfNecessary != null) {
                            mucCreateConfigFormHandleCreateOrJoinIfNecessary.makeInstant();
                        }
                    } catch (InterruptedException | SmackException.NotConnectedException e) {
                        LOGGER.log(Level.FINER, "Could not autojoin bookmarked MUC", e);
                        return;
                    } catch (SmackException.NoResponseException | XMPPException.XMPPErrorException | MultiUserChatException.NotAMucServiceException e2) {
                        LOGGER.log(Level.WARNING, "Could not autojoin bookmarked MUC", e2);
                    }
                }
            }
        } catch (InterruptedException | SmackException.NotConnectedException e3) {
            LOGGER.log(Level.FINER, "Could not get MUC bookmarks", e3);
        } catch (SmackException.NoResponseException | XMPPException.XMPPErrorException e4) {
            LOGGER.log(Level.WARNING, "Could not get MUC bookmarks", e4);
        }
    }
}
