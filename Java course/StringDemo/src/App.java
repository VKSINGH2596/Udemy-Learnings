public class App {
    public static void main(String[] args) throws Exception {
        String name = "Vaibhav";
        name = name + " Singh";
        System.out.println("Hello " + name);

        String s1 = "Vishu";
        String s2 = "Vishu";

        System.out.println(s1);
        System.out.println(s2);

        System.out.println();

        //StringBuffer example
        StringBuffer sb = new StringBuffer("VKS");
        System.out.println(sb.capacity());
        System.out.println(sb.length());

        sb.append(" GHOST");
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        System.out.println(sb);
        
        int identityHash = System.identityHashCode(sb);
        String hexAddress = Integer.toHexString(identityHash);
        System.out.println(sb.getClass().getName() + "@" + hexAddress);

        sb.append(" This is a Buffer example");
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        System.out.println(sb);

        identityHash = System.identityHashCode(sb);
        hexAddress = Integer.toHexString(identityHash);
        System.out.println(sb.getClass().getName() + "@" + hexAddress);
        
    }
}
