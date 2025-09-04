package InternalcustomProject;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.net.InetAddress;
// --- <<IS-END-IMPORTS>> ---

public final class javaService

{
	// ---( internal utility methods )---

	final static javaService _instance = new javaService();

	static javaService _newInstance() { return new javaService(); }

	static javaService _cast(Object o) { return (javaService)o; }

	// ---( server methods )---




	public static final void GetHostNameJAVAsvc (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(GetHostNameJAVAsvc)>> ---
		// @sigtype java 3.5
		try {
		
				System.out.println("Starting service execution...");
		
		        //String hostname = InetAddress.getLocalHost().getHostName() + "**New**";
		        String hostname = InetAddress.getLocalHost().getHostName();
		        IDataCursor cursor = pipeline.getCursor();
		        cursor.insertAfter("hostName", hostname);
		        cursor.destroy();
		        
		
		        System.out.println("Completing service execution...");
		
		    } catch (Exception e) {
		        throw new ServiceException("Unable to get hostname: " + e.getMessage());
		    }
		// --- <<IS-END>> ---

                
	}
}

