package javax.activation;

import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public abstract class CommandMap {
    private static CommandMap defaultCommandMap;
    private static Map map = new WeakHashMap();

    public abstract DataContentHandler createDataContentHandler(String str);

    public abstract CommandInfo[] getAllCommands(String str);

    public abstract CommandInfo getCommand(String str, String str2);

    public String[] getMimeTypes() {
        return null;
    }

    public abstract CommandInfo[] getPreferredCommands(String str);

    public static synchronized CommandMap getDefaultCommandMap() {
        CommandMap commandMap = defaultCommandMap;
        if (commandMap != null) {
            return commandMap;
        }
        ClassLoader contextClassLoader = SecuritySupport.getContextClassLoader();
        CommandMap mailcapCommandMap = (CommandMap) map.get(contextClassLoader);
        if (mailcapCommandMap == null) {
            mailcapCommandMap = new MailcapCommandMap();
            map.put(contextClassLoader, mailcapCommandMap);
        }
        return mailcapCommandMap;
    }

    public static synchronized void setDefaultCommandMap(CommandMap commandMap) {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            try {
                securityManager.checkSetFactory();
            } catch (SecurityException e) {
                ClassLoader classLoader = CommandMap.class.getClassLoader();
                if (classLoader == null || classLoader.getParent() == null || classLoader != commandMap.getClass().getClassLoader()) {
                    throw e;
                }
            }
        }
        map.remove(SecuritySupport.getContextClassLoader());
        defaultCommandMap = commandMap;
    }

    public CommandInfo[] getPreferredCommands(String str, DataSource dataSource) {
        return getPreferredCommands(str);
    }

    public CommandInfo[] getAllCommands(String str, DataSource dataSource) {
        return getAllCommands(str);
    }

    public CommandInfo getCommand(String str, String str2, DataSource dataSource) {
        return getCommand(str, str2);
    }

    public DataContentHandler createDataContentHandler(String str, DataSource dataSource) {
        return createDataContentHandler(str);
    }
}
