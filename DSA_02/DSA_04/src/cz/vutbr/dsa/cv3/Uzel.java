package cz.vutbr.dsa.cv3;

import java.util.LinkedList;
import java.util.TreeSet;

public class Uzel {
	private LinkedList<Uzel> sousede = new LinkedList<Uzel>();
	private LinkedList<Integer> vahy = new LinkedList<Integer>();
	LinkedList<Uzel> open = new LinkedList<>();
	TreeSet<Uzel> closed = new TreeSet<>();
	private Cesta cesta;
	private String posledniUzel;
	
	public void pridejSouseda(Uzel soused, int vaha){
		sousede.add(soused);
		vahy.add(vaha);
	}

	//nejkratsi cesta grafu
	public int getPrimaCena(Uzel v2) {
		
		int cena=0;
		//LinkedList<HraciPole> set = new LinkedList<HraciPole>();
		open.addFirst(v2);
		//closed.add(v2);
		//Dijkstruv algoritmus
		while (!open.isEmpty()) {
			Uzel tmp = open.removeFirst();
			if(tmp.jeReseni()) {//jeReseni()
				System.out.println("Vyreseno:" + "\n" + tmp);
				return cena;
			}
			//vyber s nejnizsi cenou/vahou od pocatecniho po getPosledni
			for (Uzel soused : sousede) {
				Uzel novy = tmp.oooooooo(soused);
				if (novy != null && !closed.contains(novy)) {
					open.addLast(novy);
					closed.add(novy);
	
				}
			}
		} return cena;
	}

	private Uzel oooooooo(Uzel soused) {
		// TODO klonuj a najdi vsechny dostupne sousedy
		Uzel novyUzel = new Uzel();
        novyUzel.sousede = new LinkedList<>(this.sousede);
        novyUzel.vahy = new LinkedList<>(this.vahy);
        novyUzel.sousede.add(soused);
        // return novyUzel;
        
        //porovnej ktery ze sousedu ma nejnizsi cenu a vrat souseda
        boolean jeMozny = novyUzel.prohledej(sousede);
		if (jeMozny) {
			return novyUzel;
		}	else {
			return null;
		} 
	}

	private boolean prohledej(LinkedList<Uzel> sousede2) {
		// TODO vrat souseda s nejnizsi cenou a cenu uloz do vahy
		
		return false;
	}

	private boolean jeReseni() {
		posledniUzel = cesta.getPosledniUzel();
		return this.equals(posledniUzel);
	}
	
	public void setCesta(Cesta cesta) {
        this.cesta = cesta;
    }
	
	/*
	 public List<Integer> dijkstra(int start, int end) {
	        PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingInt(node -> node.cost));
	        Set<Integer> closedSet = new HashSet<>();
	        Map<Integer, Integer> distances = new HashMap<>();
	        Map<Integer, Integer> predecessors = new HashMap<>();

	        openSet.add(new Node(start, 0));
	        distances.put(start, 0);

	        while (!openSet.isEmpty()) {
	            Node current = openSet.poll();
	            if (closedSet.contains(current.id)) continue;
	            closedSet.add(current.id);

	            if (current.id == end) break;

	            for (Edge edge : adjList.getOrDefault(current.id, Collections.emptyList())) {
	                if (closedSet.contains(edge.destination)) continue;

	                int newDist = distances.get(current.id) + edge.weight;
	                if (newDist < distances.getOrDefault(edge.destination, Integer.MAX_VALUE)) {
	                    distances.put(edge.destination, newDist);
	                    predecessors.put(edge.destination, current.id);
	                    openSet.add(new Node(edge.destination, newDist));
	                }
	            }
	        }

	        return reconstructPath(predecessors, start, end);
	    }

	*/
}
