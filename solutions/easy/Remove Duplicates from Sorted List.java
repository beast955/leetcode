// Title: Remove Duplicates from Sorted List
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/remove-duplicates-from-sorted-list/

                curr=curr.next;
        }
        return head;
    }
}
            if(curr.val==curr.next.val)
                curr.next=curr.next.next;
            else
